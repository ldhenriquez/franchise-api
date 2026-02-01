# Terraform - MongoDB Atlas (IaC)

Este ejemplo aprovisiona MongoDB Atlas como infraestructura como código (IaC).

> **Nota:** Necesitas una cuenta de MongoDB Atlas y credenciales (Public/Private API Key + Org ID).
> Este módulo está pensado para evaluación técnica; no incluye secretos en el repo.

## Requisitos
- Terraform >= 1.6
- Cuenta MongoDB Atlas
- API Keys y ORG ID

## Uso rápido

1) Copia variables de ejemplo:
```bash
cp terraform.tfvars.example terraform.tfvars
```

2) Completa los valores en `terraform.tfvars`.

3) Inicializa y aplica:
```bash
terraform init
terraform apply
```

4) Obtén el connection string:
```bash
terraform output mongodb_uri_example
```

Luego exporta:
```bash
export MONGODB_URI="<mongodb_uri>"
```

Y levanta la app:
```bash
mvn spring-boot:run
```

## Limpieza
```bash
terraform destroy
```
