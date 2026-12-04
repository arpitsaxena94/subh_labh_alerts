package in.shubhlabh.alerts;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="alerts_app_state")
public class AppState {
 @Id @Column(name="state_key",length=80) private String stateKey;
 @Lob @Column(nullable=false,columnDefinition="LONGTEXT") private String payload;
 @Column(name="updated_at") private LocalDateTime updatedAt;
 public AppState() {}
 public AppState(String key,String payload){this.stateKey=key;this.payload=payload;this.updatedAt=LocalDateTime.now();}
 public String getStateKey(){return stateKey;}
 public void setStateKey(String v){stateKey=v;}
 public String getPayload(){return payload;}
 public void setPayload(String v){payload=v;updatedAt=LocalDateTime.now();}
 public LocalDateTime getUpdatedAt(){return updatedAt;}
 public void setUpdatedAt(LocalDateTime v){updatedAt=v;}
}
