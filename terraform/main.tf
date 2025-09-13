 terraform {
 required_providers {
 aws = {
 source  = "hashicorp/aws"
 version = "~&gt; 5.0"
 }
 }
 }
 provider "aws" {
 region = var.aws_region
 }
 # VPC Configuration for Banking AI Services
 resource "aws_vpc" "banking_ai_vpc" {
 cidr_block           
= "10.0.0.0/16"
 enable_dns_hostnames = true
 enable_dns_support   = true
 tags = {
 Name        
= "banking-ai-vpc"
 Environment = var.environment
 Project     
= "banking-ai-transformation"
 }
 }
 # Private Subnets for AI Services
 resource "aws_subnet" "private_subnets" {
 count             
vpc_id            
cidr_block        
= length(var.availability_zones)
 = aws_vpc.banking_ai_vpc.id
 = "10.0.${count.index + 1}.0/24"
 availability_zone = var.availability_zones[count.index]
 tags = {
 Name = "banking-ai-private-subnet-${count.index + 1}"
 Type = "private"
 }
 }
 # EKS Cluster for Container Orchestration
 resource "aws_eks_cluster" "banking_ai_cluster" {
 name     
= "banking-ai-cluster"
 role_arn = aws_iam_role.eks_cluster_role.arn
 version  = "1.27"
 vpc_config {
    subnet_ids              = aws_subnet.private_subnets[*].id
    endpoint_private_access = true
    endpoint_public_access  = true
    public_access_cidrs     = ["0.0.0.0/0"]
  }
  
  enabled_cluster_log_types = ["api", "audit", "authenticator", "controllerManager", "sched
  
  depends_on = [
    aws_iam_role_policy_attachment.eks_cluster_policy
  ]
  
  tags = {
    Name        = "banking-ai-eks-cluster"
    Environment = var.environment
  }
 }
 # RDS Instance for Application Database
 resource "aws_db_instance" "banking_ai_database" {
  allocated_storage      = 100
  max_allocated_storage = 1000
  storage_type          = "gp3"
  storage_encrypted     = true
  
  engine         = "mysql"
  engine_version = "8.0"
  instance_class = "db.r5.xlarge"
  
  db_name  = "bankingai"
  username = var.db_username
  password = var.db_password
  
  vpc_security_group_ids = [aws_security_group.database_sg.id]
  db_subnet_group_name   = aws_db_subnet_group.banking_ai_db_subnet_group.name
  
  backup_retention_period = 7
  backup_window          = "03:00-04:00"
  maintenance_window     = "sun:04:00-sun:05:00"
  
  skip_final_snapshot = false
  final_snapshot_identifier = "banking-ai-db-final-snapshot-${formatdate("YYYY-MM-DD-hhmm",
  
  tags = {
    Name        = "banking-ai-database"
    Environment = var.environment
  }
 }
