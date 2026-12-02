#!/usr/bin/env bash
set -euo pipefail
LOCATION="${LOCATION:-eastus}"
RESOURCE_GROUP="${RESOURCE_GROUP:-az-loan-demo}"
ACR_NAME="${ACR_NAME:-azureloandemossdec26}"
CONTAINERAPPS_ENV="${CONTAINERAPPS_ENV:-loan-demo-env}"
CONTAINER_APP="${CONTAINER_APP:-loan-demo-app}"
az login
#az group create --name "$RESOURCE_GROUP" --location "$LOCATION" >/dev/null
#az extension add --name containerapp --upgrade
az provider register --namespace Microsoft.App
az provider register --namespace Microsoft.OperationalInsights
#az acr create --name "$ACR_NAME" --resource-group "$RESOURCE_GROUP" --sku Basic --admin-enabled false >/dev/null
ACR_ID=$(az acr show --name "$ACR_NAME" --resource-group "$RESOURCE_GROUP" --query id -o tsv)
ACR_SERVER=$(az acr show --name "$ACR_NAME" --resource-group "$RESOURCE_GROUP" --query loginServer -o tsv)
#az containerapp env create --name "$CONTAINERAPPS_ENV" --resource-group "$RESOURCE_GROUP" --location "$LOCATION" >/dev/null
if az containerapp env show --name "$CONTAINERAPPS_ENV" --resource-group "$RESOURCE_GROUP" >/dev/null 2>&1; then
    echo "Using existing Container Apps environment: $CONTAINERAPPS_ENV"
else
    echo "Creating Container Apps environment..."
    az containerapp env create --name "$CONTAINERAPPS_ENV" --resource-group "$RESOURCE_GROUP" --location "$LOCATION"
fi
#az containerapp create --name "$CONTAINER_APP" --resource-group "$RESOURCE_GROUP" --environment "$CONTAINERAPPS_ENV" --image mcr.microsoft.com/azuredocs/containerapps-helloworld:latest --target-port 8080 --ingress external
# --system-assigned >/dev/null

APP_ID=$(az containerapp show --name "$CONTAINER_APP" --resource-group "$RESOURCE_GROUP" --query identity.principalId -o tsv)
#az role assignment create --assignee-object-id "$APP_ID" --assignee-principal-type ServicePrincipal --role AcrPull --scope "$ACR_ID" >/dev/null
#az containerapp registry set --name "$CONTAINER_APP" --resource-group "$RESOURCE_GROUP" --server "$ACR_SERVER" --identity system >/dev/null
echo "ACR_ID=$ACR_ID"
echo "APP_ID=$APP_ID"
echo "AZURE_RESOURCE_GROUP=$RESOURCE_GROUP"
echo "AZURE_ACR_NAME=$ACR_NAME"
echo "AZURE_ACR_LOGIN_SERVER=$ACR_SERVER"
echo "AZURE_CONTAINERAPP_ENV=$CONTAINERAPPS_ENV"
echo "AZURE_CONTAINERAPP_NAME=$CONTAINER_APP"
