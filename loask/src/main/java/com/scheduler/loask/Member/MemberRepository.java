package com.scheduler.loask.Member;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Members, Long> {
    // 특정 파티에 속한 모든 멤버 조회
    List<Members> findByPartyId(Long partyId);

    // 캐릭터 이름으로 멤버 조회 (삭제나 검증 시 사용)
    Optional<Members> findByChrName(String chrName);
}