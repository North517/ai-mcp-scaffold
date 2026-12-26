# ai-mcp-scaffold

面向智能体应用的接入与编排层：统一了模型与企业能力的交互协议，用声明式配置取代了逐接口的编码接入，并内置安全治理与多智能体编排——让企业已有的能力，得以被模型受控、规模化地调用。

## 项目结构

```
ai-mcp-scaffold/
├── 01-MCP网关/          # MCP 网关：把 HTTP 接口配置化地包装成标准 MCP 工具
└── 02-Agent脚手架/      # 多智能体脚手架：YAML 装配 Agent 与工作流
```

## 运行前准备（重要）

出于安全考虑，仓库中**所有含密钥/密码的配置文件**均已排除，并提供了对应的 `.example` 脱敏模板。涉及以下文件：

- `application-dev.yml` / `application-prod.yml` / `application-test.yml`（数据库密码、AI api-key）
- `agent/*.yml`（智能体的 AI api-key）
- `docker-compose-*.yml`（MySQL/Redis 密码）

### 启动前请按以下步骤补全配置

1. 找到对应的 `.example` 模板，例如 `application-dev.yml.example`；
2. 复制一份，去掉末尾的 `.example` 后缀，得到 `application-dev.yml`；
3. 打开文件，把 `YOUR_API_KEY`、`YOUR_PASSWORD` 等占位符替换成你自己的真实值；
4. 保存后即可正常启动项目。

> 示例：`application-dev.yml.example` → 复制为 `application-dev.yml` → 填入你的 key。
