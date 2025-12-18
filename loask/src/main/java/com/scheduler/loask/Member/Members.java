package com.scheduler.loask.Member;

import com.scheduler.loask.Character.Characters;
import com.scheduler.loask.Party.Parties;
import com.scheduler.loask.User.Users;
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

    @ManyToOne
    @JoinColumn(name="PARTY_PK")
    private Parties party;

    @ManyToOne
    @JoinColumn(name="CHARACTER_PK")
    private Characters character;
}
