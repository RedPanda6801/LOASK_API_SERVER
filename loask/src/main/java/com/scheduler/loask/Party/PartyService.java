package com.scheduler.loask.Party;

import com.scheduler.loask.Exceptions.CustomExceptions.ForbiddenException;
import com.scheduler.loask.Exceptions.CustomExceptions.ResourceNotFoundException;
import com.scheduler.loask.Member.MemberRepository;
import com.scheduler.loask.Member.Members;
import com.scheduler.loask.User.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PartyService {
    private final PartyRepository partyRepository;
    private final UserRepository userRepository;
    private final MemberRepository memberRepository;
    @Transactional
    public void create(PartyDTO dto) {
        // 1. 유저 확인
        if(userRepository.findByName(dto.getUsrName()).isEmpty()){
            throw new ResourceNotFoundException("유저가 없습니다.");
        }
        // 2. 파티 생성
        Parties party = Parties.toEntity(dto);
        // 3. DB 반영
        Parties newParty = partyRepository.save(party);
        // 3. 멤버 생성
        Members member = new Members();
        member.setChrName(dto.getChrName());
        member.setUsrName(dto.getUsrName());
        member.setParty(newParty);
        memberRepository.save(member);
    }

    @Transactional
    public PartyDTO getParty(Long id) {
        Parties party = partyRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("해당 파티를 찾을 수 없습니다."));

        return PartyDTO.toDTO(party);
    }

    @Transactional
    public List<PartyDTO> getAllParties() {
        return partyRepository.findAll().stream()
            .map(PartyDTO::toDTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public void delete(PartyDTO dto){
        if(!dto.getLocalName().equals("root") && !dto.getUsrName().equals(dto.getLocalName())){
            throw new ForbiddenException("파티장이 아닙니다.");
        }
        Parties party = partyRepository.findById(dto.getId()).orElseThrow(() ->
            new ResourceNotFoundException("찾는 파티가 없습니다."));
        partyRepository.delete(party);
    }
}