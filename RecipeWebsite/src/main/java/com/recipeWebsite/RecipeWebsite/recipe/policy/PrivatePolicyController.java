package com.recipeWebsite.RecipeWebsite.recipe.policy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

import static org.springframework.http.HttpHeaders.CONTENT_DISPOSITION;
import static org.springframework.http.MediaType.TEXT_PLAIN;

@RestController
@RequestMapping("/private-policy/download")
public class PrivatePolicyController {

    @Value("classpath:/private-policy.txt")
    private Resource privatePolicyFile;

    @GetMapping
    public ResponseEntity<Resource> downloadPrivatePolicy() {
        try {
            return ResponseEntity.ok()
                    .header(CONTENT_DISPOSITION, "attachment; filename=private-policy.txt")
                    .contentLength(privatePolicyFile.contentLength())
                    .contentType(TEXT_PLAIN)
                    .body(privatePolicyFile);
        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
