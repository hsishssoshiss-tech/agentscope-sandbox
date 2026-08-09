package com.example;

import com.example.tools.CodeExecutionTools;
import io.agentscope.core.agent.RuntimeContext;
import io.agentscope.core.message.Msg;
import io.agentscope.core.message.UserMessage;
import io.agentscope.core.model.DashScopeChatModel;
import io.agentscope.core.tool.Toolkit;
import io.agentscope.harness.agent.HarnessAgent;
import io.agentscope.harness.agent.sandbox.impl.docker.DockerFilesystemSpec;

import java.util.Scanner;

public class SandboxCodeExecutor {

    public static void main(String[] args) {
        String apiKey = System.getenv("DASHSCOPE_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("请先设置环境变量 DASHSCOPE_API_KEY");
        }

        DashScopeChatModel model = DashScopeChatModel.builder()
            .apiKey(apiKey)
            .modelName("qwen-max")
            .build();

        DockerFilesystemSpec sandbox = new DockerFilesystemSpec()
            .image("agentscope/sandbox:latest")
            .workspaceRoot("/workspace")
            .memorySizeBytes(512L * 1024 * 1024)
            .cpuCount(1L)
            .additionalRunArgs("--network", "none");

        Toolkit toolkit = new Toolkit();
        toolkit.registerTool(new CodeExecutionTools());

        HarnessAgent agent = HarnessAgent.builder()
            .name("CodeExecutor")
            .sysPrompt("你是一个沙箱代码执行助手。需要运行代码或读写文件时，优先使用工具，并把执行边界限制在当前 workspace 内。")
            .model(model)
            .toolkit(toolkit)
            .filesystem(sandbox)
            .build();

        String sessionId = "session-" + System.currentTimeMillis();

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 沙箱代码执行助手 ===");
        System.out.println("沙箱模式: Docker");
        System.out.println("隔离级别: SESSION");
        System.out.println("输入 quit 退出");

        while (true) {
            System.out.print("\n你: ");

            String input = scanner.nextLine().trim();

            if ("quit".equalsIgnoreCase(input)) {
                break;
            }

            Msg userMsg = new UserMessage(input);

            Msg response = agent.call(
                userMsg,
                RuntimeContext.builder()
                    .sessionId(sessionId)
                    .userId("local-user")
                    .build()
            ).block();

            System.out.println("\n助手: " + response.getTextContent());
        }

        System.out.println("再见，沙箱资源将由生命周期管理器释放。");
    }
}
