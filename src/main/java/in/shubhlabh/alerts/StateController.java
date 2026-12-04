package in.shubhlabh.alerts;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class StateController {
 private final AppStateRepository repository;
 private final ObjectMapper mapper;
 public StateController(AppStateRepository repository,ObjectMapper mapper){this.repository=repository;this.mapper=mapper;}
 @GetMapping("/health") public ResponseEntity<?> health(){return ResponseEntity.ok(Map.of("status","UP","application","SHUBH LABH Alerts"));}
 @GetMapping(value="/state",produces=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<String> getState(){
  return repository.findById("main")
   .map(row->ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(row.getPayload()))
   .orElseGet(()->ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body("{\"products\":[],\"expiries\":[],\"customerDues\":[],\"supplierDues\":[],\"sales\":[],\"reminders\":[],\"settings\":{\"low\":5,\"expiry\":7,\"customerDue\":1000,\"supplierDue\":5000,\"salesTarget\":0,\"browser\":true},\"seen\":{}}"));
 }
 @PutMapping(value="/state",consumes=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<?> saveState(@RequestBody JsonNode state)throws Exception{
  if(state==null||!state.isObject())return ResponseEntity.badRequest().body(Map.of("error","A JSON object is required"));
  String payload=mapper.writeValueAsString(state);
  AppState row=repository.findById("main").orElseGet(()->new AppState("main",payload));
  row.setPayload(payload);repository.save(row);
  return ResponseEntity.ok(Map.of("saved",true,"updatedAt",row.getUpdatedAt()));
 }
 @DeleteMapping("/state") public ResponseEntity<?> clearState(){repository.deleteById("main");return ResponseEntity.ok(Map.of("deleted",true));}
}
