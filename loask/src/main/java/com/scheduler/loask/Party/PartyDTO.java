package com.scheduler.loask.Party;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PartyDTO {
    private Long id;
    @Valid
    private String raidTitle;
    @Valid
    private String usrName;
    @Valid
    private String chrName;
    @Valid
    private String level;
    private LocalDateTime endDate;
    @Valid
    private Integer maxMember;

    // 권한 확인 등을 위한 필드 (User 예시 참고)
    private String localName;

    // Entity -> DTO
    public static PartyDTO toDTO(Parties entity) {
        return PartyDTO.builder()
            .id(entity.getId())
            .raidTitle(entity.getRaidTitle())
            .usrName(entity.getUsrName())
            .chrName(entity.getChrName())
            .level(entity.getLevel())
            .endDate(entity.getEndDate())
            .maxMember(entity.getMaxMember())
            .build();
    }
}