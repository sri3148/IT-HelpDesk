package com.helpdesk;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class IncidentService {
    private final IncidentRepository incidents;
    private final UserRepository users;
    public IncidentService(IncidentRepository incidents, UserRepository users) {
        this.incidents = incidents; this.users = users;
    }
    public Incident create(TicketRequest r) {
        User user = users.findByEmail(r.email())
            .orElseGet(() -> users.save(new User(r.name(), r.email())));
        return incidents.save(new Incident(r.title(), r.description(), r.category(), r.priority(), user));
    }
    public List<Incident> list(Status status) {
        return status == null ? incidents.findAllByOrderByCreatedAtDesc()
                              : incidents.findByStatusOrderByCreatedAtDesc(status);
    }
    public Incident changeStatus(Long id, StatusRequest r) {
        Incident incident = incidents.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found"));
        try { incident.moveTo(r.status(), r.note()); }
        catch (IllegalStateException e) { throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage()); }
        return incident;
    }
}
