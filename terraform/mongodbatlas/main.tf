terraform {
  required_version = ">= 1.6.0"

  required_providers {
    mongodbatlas = {
      source  = "mongodb/mongodbatlas"
      version = ">= 1.17.0"
    }
  }
}

provider "mongodbatlas" {
  public_key  = var.mongodb_atlas_public_key
  private_key = var.mongodb_atlas_private_key
}

resource "mongodbatlas_project" "this" {
  name   = var.project_name
  org_id = var.mongodb_atlas_org_id
}

resource "mongodbatlas_cluster" "this" {
  project_id             = mongodbatlas_project.this.id
  name                   = var.cluster_name
  cluster_type           = "REPLICASET"
  cloud_backup           = false
  mongo_db_major_version = "7.0"

  provider_name               = var.provider_name
  provider_region_name        = var.provider_region_name
  provider_instance_size_name = var.instance_size_name
}

resource "mongodbatlas_database_user" "this" {
  project_id         = mongodbatlas_project.this.id
  username           = var.db_username
  password           = var.db_password
  auth_database_name = "admin"

  roles {
    role_name     = "readWrite"
    database_name = var.db_name
  }
}

resource "mongodbatlas_project_ip_access_list" "allow" {
  project_id = mongodbatlas_project.this.id
  cidr_block = var.allowed_cidr
  comment    = "Temporary allowlist for technical test"
}
