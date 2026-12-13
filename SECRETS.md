# Secrets & Local Configuration

本仓库的真实签名密钥库与敏感配置已集中托管于私有仓库：

- **私密仓库**：`https://github.com/helloV7/helloV7-secrets` (Private)
- **对应路径**：`android/WeiDianKe/`
- **本地目标文件**：`local.properties / app/heizikejiAS.keystore`

## 本地恢复步骤

1. 将私有密钥仓库克隆到本仓库的同级目录：
   ```bash
   git clone https://github.com/helloV7/helloV7-secrets.git
   ```
2. 执行同步脚本将配置与密钥文件复制（或软链接）到本仓库（目标文件已在 `.gitignore` 中忽略，不会提交到本仓库）：
   ```powershell
   # Windows PowerShell
   ..\helloV7-secrets\sync_secrets.ps1 -Repo WeiDianKe
   ```
   ```bash
   # macOS / Linux
   ../helloV7-secrets/sync_secrets.sh WeiDianKe
   ```
