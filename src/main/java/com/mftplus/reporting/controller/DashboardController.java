package com.mftplus.reporting.controller;

import com.mftplus.reporting.dto.PageResponse;
import com.mftplus.reporting.model.Dashboard;
import com.mftplus.reporting.service.DashboardService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping(
        path = "/api/v1/dashboards",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    //region GET

    @GetMapping
    public ResponseEntity<PageResponse<Dashboard>> findAll(

            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page must be zero or greater")
            int page,

            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Minimum size is 1")
            @Max(value = 100, message = "Maximum size is 100")
            int size,

            @RequestParam(required = false)
            Boolean active

    ) {

        return ResponseEntity.ok(
                dashboardService.findAll(page, size, active)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dashboard> findById( @PathVariable UUID id) {

        return ResponseEntity.ok(
                dashboardService.findById(id)
        );
    }

    //endregion

    //region POST
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Dashboard> create(

            @RequestBody
            Dashboard dashboard

    ) {

        dashboard= dashboardService.save(dashboard);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(dashboard.getId())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(dashboard);
    }

    //endregion


    //region PUT
    @PutMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Dashboard> update(

            @PathVariable UUID id,
            @RequestBody Dashboard dashboard

    ) {
        return ResponseEntity.ok(
                dashboardService.update(id, dashboard)
        );
    }
    //endregion


    //region PATCH
    @PatchMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Dashboard> patch(@PathVariable UUID id, @RequestBody Dashboard dashboard) {

        return ResponseEntity.ok(
                dashboardService.patch(id, dashboard)
        );
    }
    //endregion

    //region DELETE
    @DeleteMapping("/{id}")

    public ResponseEntity<Void> delete(@PathVariable UUID id) {

        dashboardService.deleteById(id);

        return ResponseEntity
                .noContent()
                .build();
    }

    //endregion
}
