variable "mongodb_atlas_public_key" {
  type        = string
  description = "MongoDB Atlas public API key"
}

variable "mongodb_atlas_private_key" {
  type        = string
  description = "MongoDB Atlas private API key"
  sensitive   = true
}

variable "mongodb_atlas_org_id" {
  type        = string
  description = "MongoDB Atlas organization ID"
}

variable "project_name" {
  type        = string
  description = "Atlas project name"
  default     = "franchise-api-project"
}

variable "cluster_name" {
  type        = string
  description = "Cluster name"
  default     = "franchise-api-cluster"
}

variable "provider_name" {
  type        = string
  description = "Cloud provider (AWS, GCP, AZURE)"
  default     = "AWS"
}

variable "provider_region_name" {
  type        = string
  description = "Region name"
  default     = "US_EAST_1"
}

variable "instance_size_name" {
  type        = string
  description = "Instance size (free tier may vary by Atlas)"
  default     = "M0"
}

variable "db_username" {
  type        = string
  description = "Database user"
  default     = "franchise_user"
}

variable "db_password" {
  type        = string
  description = "Database password"
  sensitive   = true
}

variable "db_name" {
  type        = string
  description = "Database name"
  default     = "franchise_db"
}

variable "allowed_cidr" {
  type        = string
  description = "CIDR to allow access (use a tight range, avoid 0.0.0.0/0 in real projects)"
  default     = "0.0.0.0/0"
}
