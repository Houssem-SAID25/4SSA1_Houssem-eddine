# Projet DevOps : Application de gestion de projets

**Étudiant :** Houssem Eddine SAID | **Classe :** 4SSA1 | **A.U. :** 2026-2027
**Module :** DevOps, ESPRIT

Chaîne DevOps complète autour d'une application Spring Boot et Angular : build Maven, analyse SonarQube et JaCoCo, intégration continue avec Jenkins, conteneurisation Docker, déploiement sur Kubernetes (Minikube) et monitoring avec Prometheus et Grafana.

## Architecture


Tout tourne dans une VM Ubuntu 22.04 gérée par **Vagrant** et **VirtualBox** (IP `192.168.33.10`).

## Technologies

| Domaine | Outil |
|---|---|
| Backend | Spring Boot 4.1, Java 17, Maven, MySQL 8 |
| Frontend | Angular, nginx |
| Gestion de code | Git, GitHub |
| Qualité | SonarQube, JaCoCo |
| CI/CD | Jenkins (Pipeline déclaratif) |
| Conteneurs | Docker, Docker Hub |
| Orchestration | Kubernetes (Minikube), kubectl |
| Monitoring | Spring Actuator, Micrometer, Prometheus, Grafana |
| Infrastructure | Vagrant, VirtualBox |

## Structure du dépôt

## Services et ports (VM 192.168.33.10)

| Service | URL |
|---|---|
| Jenkins | http://192.168.33.10:8080 |
| SonarQube | http://192.168.33.10:9000 |
| Prometheus | http://192.168.33.10:9090 |
| Grafana | http://192.168.33.10:3000 |
| Backend (Kubernetes) | http://192.168.33.10:8089 |
| Frontend (Kubernetes) | http://192.168.33.10:4200 |

## Nommage

- Dépôt Git : `4SSA1_Houssem-eddine` (format `classe_nomEtudiant`).
- Images Docker Hub : `saidhoussem/saidhoussem-4ssa1-gestionprojets` (backend) et `saidhoussem/saidhoussem-4ssa1-gestionprojets-front` (frontend). Chaque build pousse un tag `latest` et un tag égal au numéro de build Jenkins.

## Prérequis

- VirtualBox et Vagrant sur la machine hôte.
- VM Ubuntu 22.04 avec 8 Go de RAM et 4 CPU recommandés (SonarQube, Jenkins et Minikube sont gourmands).
- Java, Maven, Docker, Jenkins, kubectl et Minikube installés dans la VM.

## Lancer les outils (SonarQube, Prometheus, Grafana)

```bash
cd ~/tools
docker compose up -d
docker start mysql-dev
```

## Commandes Maven

```bash
cd backend
mvn clean
mvn compile
mvn test
mvn package
mvn install
mvn clean verify    # tests + rapport JaCoCo
```

## Lancer l'application en local

```bash
docker start mysql-dev
cd backend
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8089
```

## Pipeline Jenkins

Le `Jenkinsfile` exécute les étapes suivantes :

1. **Checkout** : récupération du code depuis GitHub.
2. **Build & Test** : `mvn clean verify` (tests unitaires et rapport JaCoCo).
3. **SonarQube** : analyse du code avec le plugin Jenkins SonarQube Scanner.
4. **Quality Gate** : le pipeline s'arrête si le seuil de qualité n'est pas respecté (webhook SonarQube vers Jenkins).
5. **Docker Build** : construction des images backend et frontend.
6. **Docker Push** : envoi sur Docker Hub (tags `latest` et numéro de build).
7. **Deploy Kubernetes** : `kubectl apply` puis mise à jour des images des déploiements.

Credentials Jenkins utilisés : `sonar-token` et `dockerhub-creds` (aucun secret n'est stocké dans le dépôt).

## Qualité du code

- **JaCoCo** mesure la couverture des tests unitaires (Mockito) des services et des contrôleurs. Le rapport est visible dans SonarQube.
- Les entités JPA et la classe `main` sont exclues de la mesure de couverture.
- Corrections de sécurité signalées par SonarQube : suppression de `@CrossOrigin("*")` (le navigateur passe par nginx, une seule origine) et utilisation de **DTO** à la place des entités dans les `@RequestBody`.

## Déploiement Kubernetes

```bash
minikube start --driver=docker --cpus=2 --memory=3072
kubectl apply -f k8s/
kubectl get pods,svc -n gestion-projets
```

Les identifiants MySQL sont stockés dans un `Secret` Kubernetes (valeurs de développement). Le backend attend MySQL grâce à un `initContainer`.

Accès depuis le PC hôte, via redirection de ports :

```bash
nohup bash -c 'while true; do kubectl -n gestion-projets port-forward --address 0.0.0.0 svc/backend 8089:8080; sleep 2; done' > ~/pf-backend.log 2>&1 &
nohup bash -c 'while true; do kubectl -n gestion-projets port-forward --address 0.0.0.0 svc/frontend 4200:80; sleep 2; done' > ~/pf-frontend.log 2>&1 &
```

Le frontend appelle l'API via `/api`, que nginx redirige vers le service `backend`.

## Monitoring

- Spring Actuator expose `/actuator/prometheus` (Micrometer).
- Prometheus collecte les métriques du backend (job `spring`, cible `192.168.33.10:8089`).
- Grafana affiche les métriques via un dashboard JVM Micrometer (ID 4701), avec Prometheus comme source de données.

## Dépannage

| Problème | Solution |
|---|---|
| Déploiement Jenkins en échec (`no route to host`) | `minikube start`, puis recopier le kubeconfig pour Jenkins |
| Tests Maven en échec (`Connection refused`) | `docker start mysql-dev` |
| SonarQube inaccessible | `docker start sonarqube` et vérifier `vm.max_map_count=262144` |
| Application inaccessible depuis le PC | relancer les commandes `port-forward` |

## Captures d'écran

Les captures sont dans `docs/screenshots/` : Maven, Git, SonarQube, Jenkins (Stage View), Docker Hub, Kubernetes, application Angular, Prometheus et Grafana.

### Galerie









