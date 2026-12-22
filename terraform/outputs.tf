output "rds_endpoint" {
  description = "Host del servidor MySQL en AWS"
  value       = aws_db_instance.mysql.address
}

output "rds_port" {
  description = "Puerto de conexion"
  value       = aws_db_instance.mysql.port
}

output "env_preview" {
  description = "Variables listas para pegar en tu archivo .env de Spring Boot"
  sensitive   = true
  value       = <<-EOT
    DB_HOST=${aws_db_instance.mysql.address}
    DB_PORT=${aws_db_instance.mysql.port}
    DB_NAME=${var.db_name}
    DB_USERNAME=${var.db_user}
    DB_PASSWORD=${var.db_pass}
    SPRING_DATASOURCE_URL=jdbc:mysql://${aws_db_instance.mysql.address}:${aws_db_instance.mysql.port}/${var.db_name}?useSSL=true&requireSSL=false&serverTimezone=UTC
  EOT
}
