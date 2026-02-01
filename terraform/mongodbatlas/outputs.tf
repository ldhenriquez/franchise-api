output "mongodb_srv" {
  description = "MongoDB SRV host (no credentials)."
  value       = mongodbatlas_cluster.this.connection_strings[0].standard_srv
}

output "mongodb_uri_example" {
  description = "Example MONGODB_URI with credentials and db name (mark as sensitive)."
  value       = "${mongodbatlas_cluster.this.connection_strings[0].standard_srv}/${var.db_name}?retryWrites=true&w=majority"
  sensitive   = true
}
