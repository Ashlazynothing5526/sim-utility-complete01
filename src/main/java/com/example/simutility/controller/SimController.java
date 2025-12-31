package com.example.simutility.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.simutility.model.SimEntity;
import com.example.simutility.repository.SimRepository;
import com.example.simutility.service.SimService;
@RestController
@RequestMapping("/api/sims")
public class SimController {
 private final SimRepository repo;
 private final SimService service;
 public SimController(SimRepository r, SimService s){this.repo=r;this.service=s;}
 @PostMapping public SimEntity create(@RequestBody SimEntity s){return repo.save(s);}
 @GetMapping public List<SimEntity> getAll(){return repo.findAll();}
 @GetMapping("/{id}")
 public SimEntity getById(@PathVariable Long id) {
  return repo.findById(id)
          .orElseThrow(() -> new RuntimeException("SIM not found"));
 }
 @PutMapping("/{id}")
 public SimEntity update(@PathVariable Long id, @RequestBody SimEntity s) {
  return service.updateSim(id, s);
 }
 @DeleteMapping("/{id}")
 public String delete(@PathVariable Long id) {
  service.deleteSim(id);
  return "Deleted";
 }
}