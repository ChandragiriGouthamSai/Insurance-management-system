
package com.insurance.insurancemanagementsystem.controller;

import com.insurance.insurancemanagementsystem.dto.PolicyRequestDTO;
import com.insurance.insurancemanagementsystem.dto.PolicyResponseDTO;
import com.insurance.insurancemanagementsystem.service.PolicyService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    // Create Policy
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PolicyResponseDTO createPolicy(
            @Valid @RequestBody PolicyRequestDTO dto) {
        return policyService.savePolicy(dto);
    }

    // Get All Policies
    @GetMapping
    public List<PolicyResponseDTO> getAllPolicies() {
        return policyService.getAllPolicies();
    }

    // Get Policy By ID
    @GetMapping("/{id}")
    public PolicyResponseDTO getPolicyById(@PathVariable Long id) {
        return policyService.getPolicyById(id);
    }

    // Update Policy
    @PutMapping("/{id}")
    public PolicyResponseDTO updatePolicy(
            @PathVariable Long id,@Valid
            @RequestBody PolicyRequestDTO dto) {
        return policyService.updatePolicy(id, dto);
    }

    // Delete Policy
    @DeleteMapping("/{id}")
    public String deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
        return "Policy deleted successfully";
    }
}
