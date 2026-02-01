@ECHO OFF
SETLOCAL

SET MVNW_DIR=%~dp0
SET WRAPPER_DIR=%MVNW_DIR%.mvn\wrapper
SET PROPS_FILE=%WRAPPER_DIR%\maven-wrapper.properties
SET JAR_FILE=%WRAPPER_DIR%\maven-wrapper.jar

IF NOT EXIST "%PROPS_FILE%" (
  ECHO Missing %PROPS_FILE%
  EXIT /B 1
)

FOR /F "tokens=1,2 delims==" %%A IN ('findstr /B "wrapperUrl=" "%PROPS_FILE%"') DO SET WRAPPER_URL=%%B
FOR /F "tokens=1,2 delims==" %%A IN ('findstr /B "distributionUrl=" "%PROPS_FILE%"') DO SET DIST_URL=%%B

IF NOT EXIST "%JAR_FILE%" (
  ECHO Downloading Maven Wrapper jar...
  powershell -Command "(New-Object Net.WebClient).DownloadFile('%WRAPPER_URL%','%JAR_FILE%')" || EXIT /B 1
)

java %JAVA_OPTS% -jar "%JAR_FILE%" -Dmaven.multiModuleProjectDirectory="%MVNW_DIR%" -Dmaven.wrapper.distributionUrl="%DIST_URL%" %*

ENDLOCAL
