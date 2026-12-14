
package com.insurance.insurancemanagementsystem.service;

import com.insurance.insurancemanagementsystem.dto.PolicyRequestDTO;
import com.insurance.insurancemanagementsystem.dto.PolicyResponseDTO;
import com.insurance.insurancemanagementsystem.entity.Customer;
import com.insurance.insurancemanagementsystem.entity.Policy;
import com.insurance.insurancemanagementsystem.repository.CustomerRepository;
import com.insurance.insurancemanagementsystem.repository.PolicyRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PolicyService {

    private final PolicyRepository policyRepository;
    private final CustomerRepository customerRepository;

    public PolicyService(PolicyRepository policyRepository,
                         CustomerRepository customerRepository) {
        this.policyRepository = policyRepository;
        this.customerRepository = customerRepository;
    }

    // Create Policy
    public PolicyResponseDTO savePolicy(PolicyRequestDTO dto) {

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        Policy policy = new Policy();

        policy.setPolicyNumber(dto.getPolicyNumber());
        policy.setPolicyType(dto.getPolicyType());
        policy.setPremiumAmount(dto.getPremiumAmount());
        policy.setCoverageAmount(dto.getCoverageAmount());
        policy.setStartDate(dto.getStartDate());
        policy.setEndDate(dto.getEndDate());
        policy.setStatus(dto.getStatus());
        policy.setCustomer(customer);

        Policy savedPolicy = policyRepository.save(policy);

        return convertToDTO(savedPolicy);
    }

    // Get All Policies
    public List<PolicyResponseDTO> getAllPolicies() {

        return policyRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get Policy By ID
    public PolicyResponseDTO getPolicyById(Long id) {

        Policy policy = policyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Policy not found"));

        return convertToDTO(policy);
    }

    // Update Policy
    public PolicyResponseDTO updatePolicy(Long id, PolicyRequestDTO dto) {

        Policy policy = policyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Policy not found"));

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        policy.setPolicyNumber(dto.getPolicyNumber());
        policy.setPolicyType(dto.getPolicyType());
        policy.setPremiumAmount(dto.getPremiumAmount());
        policy.setCoverageAmount(dto.getCoverageAmount());
        policy.setStartDate(dto.getStartDate());
        policy.setEndDate(dto.getEndDate());
        policy.setStatus(dto.getStatus());
        policy.setCustomer(customer);

        Policy updatedPolicy = policyRepository.save(policy);

        return convertToDTO(updatedPolicy);
    }

    // Delete Policy
    public void deletePolicy(Long id) {

        Policy policy = policyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Policy not found"));

        policyRepository.delete(policy);
    }

    // Convert Entity to Response DTO
    private PolicyResponseDTO convertToDTO(Policy policy) {

        PolicyResponseDTO dto = new PolicyResponseDTO();

        dto.setId(policy.getId());
        dto.setPolicyNumber(policy.getPolicyNumber());
        dto.setPolicyType(policy.getPolicyType());
        dto.setPremiumAmount(policy.getPremiumAmount());
        dto.setCoverageAmount(policy.getCoverageAmount());
        dto.setStartDate(policy.getStartDate());
        dto.setEndDate(policy.getEndDate());
        dto.setStatus(policy.getStatus());

        dto.setCustomerId(policy.getCustomer().getId());
        dto.setCustomerName(policy.getCustomer().getFullName());
        dto.setCustomerEmail(policy.getCustomer().getEmail());

        return dto;
    }
}
