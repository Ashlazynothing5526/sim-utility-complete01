package com.example.simutility.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.simutility.service.BatchUploadService;

@RestController
@RequestMapping("/api/sims")
public class BatchUploadController {

 private final BatchUploadService service;

 public BatchUploadController(BatchUploadService s) {
  this.service = s;
 }

 @PostMapping(
         value = "/batch-upload",
         consumes = "multipart/form-data"
 )
 public String upload(@RequestParam("file") MultipartFile file) throws Exception {

  if (file == null || file.isEmpty()) {
   throw new RuntimeException("File is missing or empty");
  }

  service.processCsv(file);
  return "Batch upload started";
 }
}