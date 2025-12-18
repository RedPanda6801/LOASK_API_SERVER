package com.scheduler.loask.Party;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PartyRepository extends JpaRepository<Parties, Long> {
    // 필요 시 raidTitle로 검색하는 메서드 추가 가능
    Optional<Parties> findByRaidTitle(String raidTitle);
}