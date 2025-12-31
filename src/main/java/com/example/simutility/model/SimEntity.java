package com.example.simutility.model;
import jakarta.persistence.*;
@Entity
@Table(name="sim_utilities")
public class SimEntity {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String mobileNumber;
 private String planId;
 private Integer dataPlannedGb;
 private Integer dataActualGb;
 private Integer voicePlannedMin;
 private Integer voiceActualMin;
 private Integer smsPlanned;
 private Integer smsActual;
 public Long getId(){return id;}
 public String getMobileNumber(){return mobileNumber;}
 public void setMobileNumber(String v){this.mobileNumber=v;}
 public String getPlanId(){return planId;}
 public void setPlanId(String v){this.planId=v;}
 public Integer getDataPlannedGb(){return dataPlannedGb;}
 public void setDataPlannedGb(Integer v){this.dataPlannedGb=v;}
 public Integer getDataActualGb(){return dataActualGb;}
 public void setDataActualGb(Integer v){this.dataActualGb=v;}
 public Integer getVoicePlannedMin(){return voicePlannedMin;}
 public void setVoicePlannedMin(Integer v){this.voicePlannedMin=v;}
 public Integer getVoiceActualMin(){return voiceActualMin;}
 public void setVoiceActualMin(Integer v){this.voiceActualMin=v;}
 public Integer getSmsPlanned(){return smsPlanned;}
 public void setSmsPlanned(Integer v){this.smsPlanned=v;}
 public Integer getSmsActual(){return smsActual;}
 public void setSmsActual(Integer v){this.smsActual=v;}
}