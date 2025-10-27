package com.image.aiverifier.controller;

import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import com.image.aiverifier.service.ImageClassificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/image")
public class ImageController {

    @Autowired
    private ImageClassificationService service;

    @PostMapping("/classify")
    public ResponseEntity<String> classify(@RequestParam("file") MultipartFile file) {
        try {
            String result = service.classifyImage(file.getInputStream());
            return ResponseEntity.ok("Prediction: " + result);
        } catch (IOException | ModelException | TranslateException e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}
