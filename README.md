# 🚀 Kubernetes Monorepo CronJob Demo

這是一個示範如何將傳統 `docker-compose` 微服務架構無縫遷移至 **Kubernetes (KIND)** 叢集的專案。此外，本專案實作了業界非常熱門的 **Monorepo CronJob 架構**，也就是讓網站 API 伺服器與定時任務 (CronJob) 使用「完全一致的 Source Code 與 Docker Image」，僅透過 K8s 部署參數進行行為切換。

## ✨ 核心亮點 (Features)

1. **Spring Boot 3 + Spring Data JPA**：現代化後端架構。
2. **Kubernetes 部署 (KIND)**：包含 `Deployment`、`Service`、`ConfigMap` 與 `CronJob` 之完整配置。
3. **優雅的排程任務 (CronJob)**：使用了 Spring Boot `CommandLineRunner` 攔截機制，當給予 `--run-cronjob` 啟動參數時，容器會自動執行 JPA 報表撰寫邏輯，並以 Exit Code 0 完美關閉！
4. **自動日誌回收 (History Limits)**：展示了如何透過 Kubernetes 管理 CronJob 歷史紀錄數量。
5. **整合 Swagger UI**：提供 `/swagger-ui/index.html` 以方便進行 API 測試。
6. **環境變數抽離 (12-Factor App)**：透過 Kubernetes `.yaml` 動態注入 `SPRING_DATASOURCE_URL`，無須重新 Build Image 即可切換連線位置。

## 📁 專案結構

- `/k8s/` - Kubernetes 部署檔案 (`mariadb.yaml`, `member-api.yaml`, `db-writer-cronjob.yaml`, `adminer.yaml`)
- `/member-api/` - Spring Boot 原生專案代碼，包含 JPA 邏輯與 Service
- `/mariadb/` - SQL 基礎結構初始化腳本 (`init.sql`)

## 🛠️ 如何在本地執行？

這是一個為本地 **KIND** (Kubernetes in Docker) 設計的開發環境：

1. **建立虛擬叢集**  
   ```bash
   kind create cluster --name member-cluster
   ```
2. **封裝映像檔並載入叢集**  
   (根目錄已備妥 docker-compose 供本地編譯之用)
   ```bash
   docker compose build member_api
   kind load docker-image member-project-member_api:latest --name member-cluster
   ```
3. **佈署到 Kubernetes**  
   ```bash
   kubectl apply -f k8s/
   ```
4. **進行本地端口轉發 (Port-Forward)**  
   - 存取 API 與 Swagger： `kubectl port-forward svc/member-api-service 8080:8080`
   - 存取 Adminer： `kubectl port-forward svc/adminer-service 8081:8080`

> 💡 **注意事項 (Secrets)**: 本專案為教學展示環境，因此 MariaDB 帳號密碼皆採用硬編碼 (`root` / `spring123`)，請勿將此類寫法直接用於正式機生產環境 (Production) 中！正式環境建議使用 Kubernetes `Secrets` 進行管理。
