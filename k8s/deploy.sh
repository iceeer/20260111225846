#!/bin/bash

# Property Management System Kubernetes Deployment Script

set -e

echo "============================================"
echo "Property Management System K8s Deployment"
echo "============================================"

# Create namespace
echo "Creating namespace..."
kubectl apply -f k8s/namespace.yaml

# Create secrets (update these values before deployment)
echo "Creating secrets..."
kubectl apply -f k8s/secret.yaml

# Create configmaps
echo "Creating configmaps..."
kubectl apply -f k8s/configmap.yaml

# Deploy MySQL
echo "Deploying MySQL..."
kubectl apply -f k8s/mysql-deployment.yaml
echo "Waiting for MySQL to be ready..."
kubectl wait --for=condition=ready pod -l app=mysql -n property-system --timeout=300s

# Deploy Redis
echo "Deploying Redis..."
kubectl apply -f k8s/redis-deployment.yaml
echo "Waiting for Redis to be ready..."
kubectl wait --for=condition=ready pod -l app=redis -n property-system --timeout=180s

# Build and push Docker image (uncomment and update as needed)
# echo "Building Docker image..."
# docker build -t property-management:1.0.0 .
# docker tag property-management:1.0.0 your-registry/property-management:1.0.0
# docker push your-registry/property-management:1.0.0

# Deploy application
echo "Deploying Property Management System..."
kubectl apply -f k8s/deployment.yaml

# Wait for deployment to be ready
echo "Waiting for deployment to be ready..."
kubectl wait --for=condition=available deployment/property-management -n property-system --timeout=300s

# Display status
echo ""
echo "============================================"
echo "Deployment completed!"
echo "============================================"
echo ""
echo "To check the status:"
echo "  kubectl get pods -n property-system"
echo "  kubectl get services -n property-system"
echo "  kubectl get ingress -n property-system"
echo ""
echo "To view logs:"
echo "  kubectl logs -f -n property-system -l app=property-management"
echo ""
echo "To get the external IP/Port:"
echo "  kubectl get service property-management-service -n property-system"
echo ""
