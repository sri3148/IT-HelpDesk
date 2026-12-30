package com.helpdesk;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity @Table(name = "incidents")
public class Incident {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String title;
    @Column(length = 2000) private String description;
    @Enumerated(EnumType.STRING) private Category category;
    @Enumerated(EnumType.STRING) private Priority priority;
    @Enumerated(EnumType.STRING) private Status status = Status.PENDING;
    @ManyToOne(optional = false) private User user;
    private LocalDateTime createdAt = LocalDateTime.now();
    @OneToMany(mappedBy = "incident", cascade = CascadeType.ALL)
    @OrderBy("changedAt")
    private List<ResolutionHistory> history = new ArrayList<>();

    protected Incident() {}
    public Incident(String title, String description, Category category, Priority priority, User user) {
        this.title = title; this.description = description;
        this.category = category; this.priority = priority; this.user = user;
        history.add(new ResolutionHistory(this, status, "Ticket created"));
    }

    // Business rule: resolved is final, and every change is recorded
    public void moveTo(Status next, String note) {
        if (status == Status.RESOLVED) throw new IllegalStateException("Ticket is already resolved");
        if (next == status) throw new IllegalStateException("Ticket already has this status");
        status = next;
        history.add(new ResolutionHistory(this, next, note));
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public Priority getPriority() { return priority; }
    public Status getStatus() { return status; }
    public User getUser() { return user; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<ResolutionHistory> getHistory() { return history; }
}
