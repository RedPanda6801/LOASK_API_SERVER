package com.scheduler.loask.Member;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/")
    public ResponseEntity<?> addMember(@RequestBody MemberDTO dto) {
        memberService.addMember(dto);
        return ResponseEntity.ok().body(dto.getChrName() + "님이 파티에 참여했습니다.");
    }

    @GetMapping("/party/{partyId}")
    public ResponseEntity<List<MemberDTO>> getMembersByParty(@PathVariable Long partyId) {
        return ResponseEntity.ok().body(memberService.getMembersByParty(partyId));
    }

    @DeleteMapping("/")
    public ResponseEntity<?> deleteMember(@RequestBody MemberDTO dto) {
        memberService.deleteMember(dto);
        return ResponseEntity.ok().body("멤버 삭제 성공");
    }
}