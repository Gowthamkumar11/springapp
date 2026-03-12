package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.annotation.Nonnull;

import org.springframework.lang.NonNull;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineer> getSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }

    public void insertSoftwareEngineer(@NonNull SoftwareEngineer softwareEngineer) {
        softwareEngineerRepository.save(softwareEngineer);
    }

    public void clearSoftwareEngineers() {
        softwareEngineerRepository.deleteAll();
    }

    public void clearSoftwareEngineerById(@NonNull Integer id) {
        if (!softwareEngineerRepository.existsById(id)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND,
                    "SoftwareEngineer with id " + id + " not found");
        }
        softwareEngineerRepository.deleteById(id);
    }

    public SoftwareEngineer getSoftwareEngineerById(@NonNull Integer id) {
        return softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "SoftwareEngineer with id " + id + " not found"));
    }

    public void modifySoftwareEngineerById(int id, SoftwareEngineer softwareEngineer) {
        SoftwareEngineer existingEngineer = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.OK,
                        "SoftwareEngineer with id " + id + " not found"));
        if (!softwareEngineerRepository.existsById(id)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND,
                    "SoftwareEngineer with id " + id + " not found");
        }
        existingEngineer.setName(softwareEngineer.getName());
        existingEngineer.setTechStack(softwareEngineer.getTechStack());

        softwareEngineerRepository.save(existingEngineer);
    }

}
