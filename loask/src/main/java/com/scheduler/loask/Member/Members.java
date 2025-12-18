package com.scheduler.loask.Member;

import com.scheduler.loask.Party.Parties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Members {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name="USR_NAME")
    String usrName;

    @Column(name="CHR_NAME")
    String chrName;

    @ManyToOne
    @JoinColumn(name="PARTY_PK")
    private Parties party;

    // DTO -> Entity (연관된 파티 객체를 함께 받음)
    public static Members toEntity(MemberDTO dto, Parties party) {
        return Members.builder()
            .chrName(dto.getChrName())
            .party(party)
            .build();
    }
}
