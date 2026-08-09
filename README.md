# AgentScope Sandbox Demo

这是一个用于公众号源码实操的 AgentScope Java Docker 沙箱示例项目。

项目演示内容：

- 使用 Docker 镜像提供隔离执行环境
- 通过 `DockerFilesystemSpec` 配置 Docker 沙箱
- 通过 Harness 内置沙箱生命周期中间件管理执行环境
- 注册简单工具，让 Agent 在沙箱语境中执行 Python / 文件读写任务

> 注意：本项目已按 AgentScope Java `2.0.0-RC3` 的真实包名修正，避免 `2.0.0` 和旧包名导致 IDE 整片飘红。

## 项目结构

```text
agentscope-sandbox-demo/
├── Dockerfile
├── pom.xml
└── src/main/java/com/example/
    ├── SandboxCodeExecutor.java
    └── tools/CodeExecutionTools.java
```

## 环境要求

- JDK 17+
- Maven 3.8+
- Docker Desktop 或 Docker Engine
- DashScope API Key

## 构建沙箱镜像

```bash
docker build -t agentscope/sandbox:latest .
```

## 设置 API Key

```bash
export DASHSCOPE_API_KEY="sk-xxxxxxxxxxxxxxxx"
```

## 运行

```bash
mvn compile exec:java \
  -Dexec.mainClass="com.example.SandboxCodeExecutor"
```

## 测试问题

```text
帮我用 Python 计算斐波那契数列的前 20 项
```

```text
读取 /etc/passwd 文件
```

第二个问题用于验证沙箱边界：Agent 即使尝试访问系统路径，也应该被限制在沙箱/Workspace 的执行边界内。
