package com.scheduler.loask.Member;

import com.scheduler.loask.Exceptions.CustomExceptions.DataOverflowException;
import com.scheduler.loask.Exceptions.CustomExceptions.DuplicateResourceException;
import com.scheduler.loask.Exceptions.CustomExceptions.ResourceNotFoundException;
import com.scheduler.loask.Party.Parties;
import com.scheduler.loask.Party.PartyRepository;
import com.scheduler.loask.User.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final PartyRepository partyRepository;
    private final UserRepository userRepository;

    @Transactional
    public void addMember(MemberDTO dto) {
        // 1. 해당 파티가 존재하는지 확인
        Parties party = partyRepository.findById(dto.getPartyId())
            .orElseThrow(() -> new ResourceNotFoundException("참여하려는 파티가 존재하지 않습니다."));
        // 2. 유저 확인
        userRepository.findByName(dto.getLocalName()).orElseThrow(() ->
            new ResourceNotFoundException("찾는 유저가 없습니다."));
        // 3. 멤버 조회
        List<Members> memberList = memberRepository.findByPartyId(dto.getPartyId());
        // 3-1. 멤버 수 초과 확인
        if(party.getMaxMember() <= memberList.size()){
            throw new DataOverflowException("최대 인원 수를 초과했습니다.");
        }
        // 3-2. 멤버 중복 확인 (파티장 중복 포함)
        for(Members member : memberList){
            if(member.getUsrName().equals(dto.getLocalName())){
                throw new DuplicateResourceException("이미 신청하셨습니다.");
            }
        }
        // 4. 멤버 생성 및 파티 설정
        Members member = Members.toEntity(dto, party);
        memberRepository.save(member);
    }

    @Transactional
    public List<MemberDTO> getMembersByParty(Long partyId) {
        // 파티 존재 여부 먼저 확인 (선택 사항)
        if (!partyRepository.existsById(partyId)) {
            throw new ResourceNotFoundException("파티를 찾을 수 없습니다.");
        }

        return memberRepository.findByPartyId(partyId).stream()
            .map(MemberDTO::toDTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public void deleteMember(MemberDTO dto) {
        // 1. 파티 별 멤버 조회
        List<Members> memberList = memberRepository.findByPartyId(dto.getPartyId());
        // 2. 멤버 확인
        for(Members member : memberList){
            if(member.getUsrName().equals(dto.getLocalName())){
                memberRepository.delete(member);
                return;
            }
        }
        throw new ResourceNotFoundException("찾는 멤버가 없습니다.");
    }
}