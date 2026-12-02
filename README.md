# Loan Portfolio Dashboard — GitHub Actions + Azure

A small full-stack Java sample. Spring Boot serves a browser dashboard (HTML/CSS/JavaScript) and REST APIs. The UI calls the Java backend and displays synthetic loan portfolio data.

## Stack
Java 21, Spring Boot 3.4, Spring Data JPA, H2 (local), PostgreSQL (Docker), Maven, Docker, GitHub Actions, Azure Container Registry and Azure Container Apps.

## Run locally
Requires JDK 21 and Maven 3.9+.
```bash
mvn spring-boot:run
```
Open http://localhost:8080. Or run with PostgreSQL: `docker compose up --build`.

APIs: `GET /api/dashboard/summary`, `GET /api/loans`, `POST /api/loans`.

## Push to GitHub
Create a GitHub repository, then from this directory:
```bash
git init
git add .
git commit -m "Initial loan portfolio dashboard"
git branch -M main
git remote add origin https://github.com/<OWNER>/<REPOSITORY>.git
git push -u origin main
```

The workflow `.github/workflows/azure-deploy.yml` runs Maven tests for pull requests and pushes. On `main`, it tests, authenticates to Azure using GitHub OIDC, builds/pushes the image to ACR, and updates Azure Container Apps.

## One-time Azure provisioning
You need an Azure subscription and permissions to create resource groups, ACR, Container Apps, role assignments and an Entra app registration.

Edit defaults in `scripts/azure-bootstrap.sh` if required, then run with Azure CLI:
```bash
chmod +x scripts/azure-bootstrap.sh
./scripts/azure-bootstrap.sh
```
It creates a resource group, Basic ACR (admin disabled), Container Apps environment and app with external HTTPS ingress on port 8080. It assigns the app's system identity `AcrPull` on ACR and configures managed-identity registry access. The app starts with a public placeholder image until the first GitHub deployment.

## Configure GitHub OIDC
1. Create a Microsoft Entra app registration and service principal for GitHub deployment.
2. In App registrations -> your app -> Certificates & secrets -> Federated credentials, add a credential:
   - Organization: your GitHub owner
   - Repository: your repository
   - Entity type: Branch
   - Branch: `main`
   - Audience: `api://AzureADTokenExchange`
   - Subject must be `repo:<OWNER>/<REPOSITORY>:ref:refs/heads/main`
3. Grant the service principal `AcrPush` on the ACR resource.
4. Grant it permission to update the Container App. For this sample, `Contributor` scoped to the resource group is the straightforward option; use least-privilege custom roles in production.
5. Record the app/client ID, tenant ID and subscription ID.

## GitHub repository variables
Go to Settings -> Secrets and variables -> Actions.

Add repository **secrets**:
- `AZURE_CLIENT_ID` — Entra application/client ID
- `AZURE_TENANT_ID` — Entra tenant ID
- `AZURE_SUBSCRIPTION_ID` — Azure subscription ID

Add repository **variables**:
- `AZURE_RESOURCE_GROUP` — resource group name
- `AZURE_ACR_NAME` — ACR resource name
- `AZURE_ACR_LOGIN_SERVER` — e.g. `myregistry.azurecr.io`
- `AZURE_CONTAINERAPP_NAME` — Container App name

The bootstrap script prints the four variable values. No client secret is needed with OIDC. Push to `main` or use Actions -> Build and deploy to Azure Container Apps -> Run workflow. The action log prints the deployed HTTPS URL.

## Persistent database
The default H2 database is in-memory and resets on container restart. For persistent cloud data, provision managed PostgreSQL and configure the Container App:
- `SPRING_DATASOURCE_URL` = `jdbc:postgresql://<server>:5432/portfolio?sslmode=require`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

Configure network access and store the password as a Container Apps secret or in Key Vault, never in Git.

## Limitations
Synthetic data only. This is a learning sample, not a production banking application. It has no authentication, authorization, audit trail, underwriting, payments or production customer-data controls.
