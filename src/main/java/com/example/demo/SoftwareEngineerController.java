package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.micrometer.common.lang.NonNull;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping()
    public List<SoftwareEngineer> getEngineers() {

        return softwareEngineerService.getSoftwareEngineers();

        // List.of(new SoftwareEngineer(1, "Gowtham", "flutter,dart,java,sprint"),
        // new SoftwareEngineer(2, "Eswaran", "flutter,dart,web"));
    }

    @GetMapping("/{id}")
    public SoftwareEngineer getEngineerById(@PathVariable int id) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }

    @GetMapping("/clear/{id}")
    public void clearSoftwareEngineerById(@PathVariable int id) {
        softwareEngineerService.clearSoftwareEngineerById(id);
    }

    @GetMapping("/clear")
    public void clearAllSoftwareEngineers() {
        softwareEngineerService.clearSoftwareEngineers();
    }

    @PostMapping()
    public void addNewSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer) {
        if (softwareEngineer != null) {
            softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
        }
    }

    @PostMapping("/modify/{id}")
    public void modifySoftwareEngineerById(@PathVariable int id, @RequestBody SoftwareEngineer softwareEngineer) {
        if (softwareEngineer != null) {
            softwareEngineerService.modifySoftwareEngineerById(id, softwareEngineer);
        }
    }

}
