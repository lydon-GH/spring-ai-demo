package com.lydon.mcpserver.api;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
public class ImageSearchTool {
    private static final String API_KEY = "ciC7M3SMwTUFH5lKCmgkxu1W3E4stu5MDrINUonCw9PR7dSSgNYiJ515";
    private static final String API_URL = "https://api.pexels.com/v1/search";

    @Tool(description="search img from web")
    public String searchImage(@ToolParam(description="Search query keyword") String query){
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", API_KEY);

            HttpEntity<String> entity = new HttpEntity<>(headers);

            String url = API_URL + "?query=" + query + "&per_page=5"; // Fetch 5 images per request

            ResponseEntity<Map> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    Map.class
            );

            Map<String, Object> body = response.getBody();
            if (body != null && body.containsKey("photos")) {
                List<Map<String, Object>> photos = (List<Map<String, Object>>) body.get("photos");

                StringBuilder result = new StringBuilder();
                for (int i = 0; i < photos.size(); i++) {
                    Map<String, Object> photo = photos.get(i);
                    Map<String, String> src = (Map<String, String>) photo.get("src");

                    if (i > 0) {
                        result.append(",");
                    }
                    result.append(src.get("original"));
                }

                return result.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ""; // Return empty string if no images found or error occurred
    }
}
