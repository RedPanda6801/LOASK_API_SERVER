package com.scheduler.loask.Member;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MemberDTO {
    private Long id;
    private String chrName;
    private String usrName;
    private Long partyId; // 연관된 파티의 ID
    private String localName;

    // Entity -> DTO
    public static MemberDTO toDTO(Members entity) {
        return MemberDTO.builder()
            .id(entity.getId())
            .usrName(entity.getUsrName())
            .chrName(entity.getChrName())
            .partyId(entity.getParty().getId())
            .build();
    }
}