package com.scheduler.loask.Character;

import com.scheduler.loask.Member.Members;
import com.scheduler.loask.Party.Parties;
import com.scheduler.loask.User.Users;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Characters {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String usrName;

    @Column(unique = true)
    String chrName;

    String chrLevel;

    String atkLevel;

    String classType;

    @OneToMany(mappedBy="character", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Members> members;
}
