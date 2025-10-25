package com.udyamik.springai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

@Component
public class MCPTools {

    private static final Logger log = LoggerFactory.getLogger(MCPTools.class);

    // tool
    @McpTool(name = "vega-latest-videos", description = "I will return Dan vega's last 3 videos")
    public String getLatestVideos(){
        var videos = """
                - **Spring AI 1.1.0 is HERE! Google Gemini Integration Made Easy (No More Vertex)**
                
                - **Stop using outdated AI! Add Web Search to Your Spring AI Applications**
                
                - **Spring AI Logging Made Simple: See Every Request and Response to Your LLM**
                """;

        return videos;
    }

    // resources

    // prompt


}
