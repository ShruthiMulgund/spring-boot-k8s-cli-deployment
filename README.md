# Deploy Spring Boot App to Kubernetes Locally (CLI Only)

This guide explains how to deploy a Spring Boot application to a local Kubernetes cluster using **kubectl CLI commands** (`create deployment` and `expose`) instead of YAML manifests.

---

## 🛠️ Prerequisites

Before starting, make sure you have the following installed:

- **Java JDK** – to build and run Spring Boot
- **Maven or Gradle** – for building the app
- **Docker** – to containerize the app
- **Kubectl** – Kubernetes CLI tool
- **Minikube** (or Kind) – to run Kubernetes locally

Verify installation:
```bash
java -version
mvn -v   # or gradle -v
docker --version
kubectl version --client
minikube version
```

## Steps:

- Build your Docker image 
- Start minikube
``` 
minikube start 
```
- Create deployment via CLI
```
kubectl create deployment <give-the-deployment-name> --image <image-name:version> --port=8080
```
- Check deployments' status
```
kubectl get deployment
```
- Describe your deployments
```
kubectl describe deployment <deployment-name>
```
- Check pod status
```
kubectl get pods
```
- Check logs within pod to see if your spring boot app is running
```
kubectl logs <pod-name>
```
- To access application outside cluster, expose deployment to create a service object 
```
kubectl expose deployment <deployment-name> --type=NodePort
```
- Check services
```
kubectl get service
```
- To get the service url/proxy url to access the application endpoint 
```
minikube service <service-name> --url
```
- To access the minikube dashboard
``` 
minikube dashboard
```
- Once done, stop minikube via CLI or on the Docker Desktop app
```
minikube stop
```

