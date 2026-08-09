package com.example.tools;

import io.agentscope.core.tool.Tool;
import io.agentscope.core.tool.ToolParam;

public class CodeExecutionTools {

    @Tool(
        name = "execute_python",
        description = "在沙箱环境中执行 Python 代码并返回结果。代码会在隔离的 Docker 容器中运行。"
    )
    public String executePython(
        @ToolParam(
            name = "code",
            description = "要执行的 Python 代码"
        )
        String code
    ) {
        return "SUBMITTED:" + code;
    }

    @Tool(
        name = "read_file",
        description = "读取沙箱环境中的文件内容"
    )
    public String readFile(
        @ToolParam(
            name = "path",
            description = "文件路径，相对于沙箱工作目录"
        )
        String path
    ) {
        return "READ:" + path;
    }

    @Tool(
        name = "write_file",
        description = "在沙箱环境中写入文件"
    )
    public String writeFile(
        @ToolParam(
            name = "path",
            description = "文件路径，相对于沙箱工作目录"
        )
        String path,

        @ToolParam(
            name = "content",
            description = "文件内容"
        )
        String content
    ) {
        return "WRITE:" + path + ":" + content;
    }
}
