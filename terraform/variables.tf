variable "aws_region" {
  description = "Region de AWS donde se creara el RDS"
  type        = string
  default     = "us-east-1"
}

variable "project_name" {
  description = "Prefijo para nombrar los recursos en AWS"
  type        = string
  default     = "apifranquicias"
}

variable "db_name" {
  description = "Nombre inicial de la base de datos en MySQL"
  type        = string
  default     = "DBFranquicias"
}

variable "db_user" {
  description = "Usuario maestro de MySQL"
  type        = string
}

variable "db_pass" {
  description = "Contrasena maestra de MySQL (minimo 8 caracteres, sin /, @, ni comillas)"
  type        = string
  sensitive   = true
}

variable "allowed_cidrs" {
  description = "Lista de IPs autorizadas para conectarse al puerto 3306"
  type        = list(string)
  default     = ["0.0.0.0/0"]
}
