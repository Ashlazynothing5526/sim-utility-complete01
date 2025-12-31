package com.example.simutility.service;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;import java.util.*;import java.util.concurrent.*;
import com.example.simutility.model.SimEntity;
import com.example.simutility.repository.SimRepository;
@Service
public class BatchUploadService {
 private final SimRepository repo;
 private final ExecutorService ex=Executors.newFixedThreadPool(5);
 public BatchUploadService(SimRepository r){this.repo=r;}
 public void processCsv(MultipartFile f) throws Exception{
  BufferedReader br=new BufferedReader(new InputStreamReader(f.getInputStream()));
  List<SimEntity> batch=new ArrayList<>();
  br.readLine();
  String l;
  while((l=br.readLine())!=null){
   String[] d=l.split(",");
   SimEntity s=new SimEntity();
   s.setMobileNumber(d[0]);
   s.setPlanId(d[1]);
   s.setDataPlannedGb(Integer.parseInt(d[2]));
   s.setDataActualGb(Integer.parseInt(d[3]));
   s.setVoicePlannedMin(Integer.parseInt(d[4]));
   s.setVoiceActualMin(Integer.parseInt(d[5]));
   s.setSmsPlanned(Integer.parseInt(d[6]));
   s.setSmsActual(Integer.parseInt(d[7]));
   batch.add(s);
   if(batch.size()==50){save(batch);batch=new ArrayList<>();}
  }
  if(!batch.isEmpty())save(batch);
 }
 private void save(List<SimEntity> b){ex.submit(()->repo.saveAll(b));}
}