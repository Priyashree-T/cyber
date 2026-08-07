package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.MitreDTOs.MitreMappingResponse;
import com.cybersec.sentinel.dto.MitreDTOs.TacticMatrixResponse;
import com.cybersec.sentinel.entity.MitreAttackMapping;
import com.cybersec.sentinel.repository.MitreAttackRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MitreAttackService {

    private final MitreAttackRepository mitreRepository;

    public MitreAttackService(MitreAttackRepository mitreRepository) {
        this.mitreRepository = mitreRepository;
    }

    public Optional<MitreMappingResponse> getMappingForAttackType(String attackType) {
        return mitreRepository.findByAttackType(attackType)
                .map(this::mapToResponse);
    }

    public List<MitreMappingResponse> getAllMappings() {
        return mitreRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<TacticMatrixResponse> getTacticMatrix() {
        List<MitreAttackMapping> all = mitreRepository.findAll();
        Map<String, List<MitreAttackMapping>> grouped = all.stream()
                .collect(Collectors.groupingBy(MitreAttackMapping::getTacticId));

        List<TacticMatrixResponse> matrix = new ArrayList<>();
        grouped.forEach((tacticId, mappings) -> {
            String tacticName = mappings.get(0).getTacticName();
            List<MitreMappingResponse> responses = mappings.stream()
                    .map(this::mapToResponse)
                    .collect(Collectors.toList());

            matrix.add(TacticMatrixResponse.builder()
                    .tacticId(tacticId)
                    .tacticName(tacticName)
                    .techniqueCount(responses.size())
                    .techniques(responses)
                    .build());
        });

        return matrix;
    }

    private MitreMappingResponse mapToResponse(MitreAttackMapping entity) {
        return MitreMappingResponse.builder()
                .attackType(entity.getAttackType())
                .tacticId(entity.getTacticId())
                .tacticName(entity.getTacticName())
                .techniqueId(entity.getTechniqueId())
                .techniqueName(entity.getTechniqueName())
                .killChainPhase(entity.getKillChainPhase())
                .description(entity.getDescription())
                .mitigationGuide(entity.getMitigationGuide())
                .build();
    }
}
