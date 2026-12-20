# Lab 18 Git : Configuration Kubernetes avec ConfigMaps et Secrets

Dépôt : `https://github.com/lahsainiyassine/lab18-git`

Externalisation de configuration Spring Boot sous Kubernetes via `ConfigMap` (`configmap-app.yaml`, `app-properties.properties`), `Secret` Opaque encodé Base64 (`secret-db.yaml`), et injection `envFrom` / `secretKeyRef` / `volumeMounts` (`/config`) dans `deployment.yaml`.

## Commandes principales

```bash
kubectl apply --dry-run=client -f k8s/
kubectl create secret generic db-credentials --from-literal=username=dbuser --from-literal=password=SuperSecretPwd123
kubectl rollout restart deployment spring-boot-demo
```

## Captures d'écran d'exécution

### 1. Application Spring Boot lisant `APP_MESSAGE`, `APP_ENVIRONMENT` et `SPRING_DATASOURCE_USERNAME`
![Application Spring Boot lisant `APP_MESSAGE`, `APP_ENVIRONMENT` et `SPRING_DATASOURCE_USERNAME`](screenshots/01-config-injectee-live-8080.png)

### 2. Validation `kubectl apply --dry-run=client` sur ConfigMap, Secret et Deployment
![Validation `kubectl apply --dry-run=client` sur ConfigMap, Secret et Deployment](screenshots/02-kubectl-dry-run-configmap-secret.png)

### 3. Manifest `k8s/deployment.yaml` (`envFrom`, `secretKeyRef`, `/config`)
![Manifest `k8s/deployment.yaml` (`envFrom`, `secretKeyRef`, `/config`)](screenshots/03-deployment-envfrom-secretkeyref.png)
