package in.shubhlabh.alerts;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerts_app_state")
public class AppState {

    @Id
    @Column(name = "state_key", length = 80)
    private String stateKey;

    // PostgreSQL column is TEXT. Do not use @Lob here:
    // Hibernate may map @Lob String to an OID/large-object value.
    @Column(name = "payload", nullable = false, columnDefinition = "TEXT")
    private String payload;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public AppState() {
    }

    public AppState(String key, String payload) {
        this.stateKey = key;
        this.payload = payload;
        this.updatedAt = LocalDateTime.now();
    }

    public String getStateKey() {
        return stateKey;
    }

    public void setStateKey(String value) {
        this.stateKey = value;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String value) {
        this.payload = value;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime value) {
        this.updatedAt = value;
    }
}
