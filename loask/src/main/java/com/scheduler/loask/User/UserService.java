package com.scheduler.loask.User;

import com.scheduler.loask.Exceptions.CustomExceptions.DuplicateUserException;
import com.scheduler.loask.Exceptions.CustomExceptions.ForbiddenException;
import com.scheduler.loask.Exceptions.CustomExceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
@RequestMapping
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public void create(UserDTO dto){
        // 1. name 중복 확인
        userRepository.findByName(dto.getName()).ifPresent(e -> {
            throw new DuplicateUserException("중복된 유저 이름입니다.");
        });
        // 2. User 생성
        Users user = Users.toEntity(dto);
        userRepository.save(user);
    }

    @Transactional
    public void delete(UserDTO dto){
        // 1. 본인 또는 루트계정 확인
        if(!dto.getLocalName().equals("root") && !dto.getName().equals(dto.getLocalName())){
            throw new ForbiddenException("본인만 삭제할 수 있습니다.");
        }
        // 2. 삭제 로직
        userRepository.delete(
            userRepository.findByName(dto.getName()).orElseThrow(() ->
                new ResourceNotFoundException("찾는 유저가 없습니다.")
        ));
    }
}
