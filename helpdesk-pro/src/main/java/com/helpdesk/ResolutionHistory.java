package com.helpdesk;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "resolution_history")
public class ResolutionHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false) @JsonIgnore private Incident incident;
    @Enumerated(EnumType.STRING) private Status status;
    @Column(length = 1000) private String note;
    private LocalDateTime changedAt = LocalDateTime.now();
    protected ResolutionHistory() {}
    ResolutionHistory(Incident incident, Status status, String note) {
        this.incident = incident; this.status = status; this.note = note;
    }
    public Status getStatus() { return status; }
    public String getNote() { return note; }
    public LocalDateTime getChangedAt() { return changedAt; }
}
