package com.ai_assistant.research_extension;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/research")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class ResearchController {
    private final ResearchService researchService;

    @PostMapping("/process")
    public ResponseEntity<String> processData(@RequestBody ResearchRequest request){
        String result = researchService.processRequest(request);
        return ResponseEntity.ok(result);
    }
}
