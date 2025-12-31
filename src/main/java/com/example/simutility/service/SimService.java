package com.example.simutility.service;
import org.springframework.stereotype.Service;
import com.example.simutility.model.SimEntity;
import com.example.simutility.repository.SimRepository;
@Service
public class SimService {
 private final SimRepository repo;
 public SimService(SimRepository r){this.repo=r;}
 public SimEntity updateSim(Long id, SimEntity u){
  SimEntity e=repo.findById(id).orElseThrow();
  e.setMobileNumber(u.getMobileNumber());
  e.setPlanId(u.getPlanId());
  e.setDataPlannedGb(u.getDataPlannedGb());
  e.setDataActualGb(u.getDataActualGb());
  e.setVoicePlannedMin(u.getVoicePlannedMin());
  e.setVoiceActualMin(u.getVoiceActualMin());
  e.setSmsPlanned(u.getSmsPlanned());
  e.setSmsActual(u.getSmsActual());
  return repo.save(e);
 }
 public void deleteSim(Long id){repo.deleteById(id);}
}