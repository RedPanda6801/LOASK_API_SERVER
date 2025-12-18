package com.scheduler.loask.Party;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/party")
public class PartyController {
    private final PartyService partyService;

    @PostMapping("/")
    public ResponseEntity<?> create(@RequestBody PartyDTO dto) {
        partyService.create(dto);
        return ResponseEntity.ok().body(dto.getRaidTitle() + " 파티 생성 성공");
    }
    // 단일 조회
    @GetMapping("/{id}")
    public ResponseEntity<PartyDTO> getParty(@PathVariable Long id) {
        return ResponseEntity.ok().body(partyService.getParty(id));
    }

    @GetMapping("/")
    public ResponseEntity<List<PartyDTO>> getAllParties() {
        return ResponseEntity.ok().body(partyService.getAllParties());
    }

    @DeleteMapping("/")
    public ResponseEntity<?> delete(@RequestBody PartyDTO dto){
        partyService.delete(dto);
        return ResponseEntity.ok().body(null);
    }
}