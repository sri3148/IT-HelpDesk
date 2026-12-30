package com.helpdesk;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {
    private final IncidentService service;
    public IncidentController(IncidentService service) { this.service = service; }

    @GetMapping
    public List<Incident> list(@RequestParam(required = false) Status status) { return service.list(status); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Incident create(@Valid @RequestBody TicketRequest request) { return service.create(request); }

    @PatchMapping("/{id}/status")
    public Incident changeStatus(@PathVariable Long id, @Valid @RequestBody StatusRequest request) {
        return service.changeStatus(id, request);
    }
}
