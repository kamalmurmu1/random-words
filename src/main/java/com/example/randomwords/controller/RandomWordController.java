package com.example.randomwords.controller;

import com.example.randomwords.service.RandomWordService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/words")
@Tag(name = "Random Words API", description = "API for generating and retrieving random words")
@OpenAPIDefinition(
    info = @Info(
        title = "Random Words API",
        version = "1.0.0",
        description = "Generate random words with customizable count. Perfect for testing, demos, and word-related applications."
    )
)
public class RandomWordController {

    @Autowired
    private RandomWordService randomWordService;

    /**
     * Generate random words
     * @param count number of random words to generate (default: 1, max: 1000)
     * @return list of random words
     */
    @GetMapping("/random")
    @Operation(
        summary = "Generate random words",
        description = "Generate a specified number of random words. Count must be between 1 and 1000.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Successfully generated random words",
                content = @Content(schema = @Schema(example = "{\"success\":true,\"count\":5,\"words\":[\"apple\",\"banana\",\"cherry\",\"dragon\",\"elephant\"]}"))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Invalid count parameter (must be 1-1000)",
                content = @Content(schema = @Schema(example = "{\"success\":false,\"error\":\"Count must be between 1 and 1000\"}"))
            )
        }
    )
    public ResponseEntity<Map<String, Object>> getRandomWords(
            @Parameter(name = "count", description = "Number of random words to generate (default: 1, min: 1, max: 1000)", example = "5")
            @RequestParam(value = "count", defaultValue = "1") int count) {
        try {
            List<String> words = randomWordService.generateRandomWords(count);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("count", words.size());
            response.put("words", words);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Get all available words
     * @return list of all words in the database
     */
    @GetMapping("/all")
    @Operation(
        summary = "Get all available words",
        description = "Retrieve the complete list of all words available in the system.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Successfully retrieved all words",
                content = @Content(schema = @Schema(example = "{\"success\":true,\"count\":35,\"words\":[\"apple\",\"banana\",\"cherry\",...]}"))
            )
        }
    )
    public ResponseEntity<Map<String, Object>> getAllWords() {
        List<String> words = randomWordService.getAllWords();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("count", words.size());
        response.put("words", words);
        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint
     * @return status message
     */
    @GetMapping("/health")
    @Operation(
        summary = "Health check",
        description = "Check if the API is running and healthy.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "API is healthy and running",
                content = @Content(schema = @Schema(example = "{\"status\":\"UP\",\"message\":\"Random Words API is running\"}"))
            )
        }
    )
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Random Words API is running");
        return ResponseEntity.ok(response);
    }
}

