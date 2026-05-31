package com.insurance.service;

import com.insurance.model.Policy;
import com.insurance.model.PolicyStatus;
import com.insurance.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    public List<Policy> getAllPolicies() { return policyRepository.findAll(); }
    public Policy getPolicyById(Long id) { return policyRepository.findById(id).orElse(null); }
    public List<Policy> getPoliciesByCustomerId(Long customerId) { return policyRepository.findByCustomerId(customerId); }
    public List<Policy> getPoliciesByStatus(String status) { return policyRepository.findByStatus(PolicyStatus.valueOf(status.toUpperCase())); }
    public Policy createPolicy(Policy policy) { return policyRepository.save(policy); }

    public Policy updatePolicy(Long id, Policy details) {
        Policy policy = policyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found: " + id));
        if (details.getPolicyType() != null) policy.setPolicyType(details.getPolicyType());
        if (details.getPremiumAmount() != null) policy.setPremiumAmount(details.getPremiumAmount());
        if (details.getStatus() != null) policy.setStatus(details.getStatus());
        if (details.getDescription() != null) policy.setDescription(details.getDescription());
        if (details.getStartDate() != null) policy.setStartDate(details.getStartDate());
        if (details.getEndDate() != null) policy.setEndDate(details.getEndDate());
        return policyRepository.save(policy);
    }

    public void deletePolicy(Long id) { policyRepository.deleteById(id); }
}