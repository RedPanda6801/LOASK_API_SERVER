package com.scheduler.loask.Party;

import com.scheduler.loask.Member.Members;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Parties {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name="RAID_TITLE")
    String raidTitle;

    @Column(name="USR_NAME")
    String usrName;

    @Column(name="CHR_NAME")
    String chrName;

    @Column(name="LEVEL")
    String level;

    @Column(name="END_DATE")
    LocalDateTime endDate;

    @Column(name="MAX_MEMBER")
    Integer maxMember;

    @OneToMany(mappedBy="party", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Members> members;

    // DTO -> Entity
    public static Parties toEntity(PartyDTO dto) {
        return Parties.builder()
            .raidTitle(dto.getRaidTitle())
            .usrName(dto.getUsrName())
            .chrName(dto.getChrName())
            .level(dto.getLevel())
            .endDate(dto.getEndDate())
            .maxMember(dto.getMaxMember())
            .build();
    }
}
