package com.cts.adoptionanalyzer.userapp.service;

import com.cts.adoptionanalyzer.userapp.dto.ChangePasswordDTO;
import com.cts.adoptionanalyzer.userapp.dto.UserDTO;
import com.cts.adoptionanalyzer.userapp.exception.RecordNotFoundException;
import com.cts.adoptionanalyzer.userapp.model.UserEntity;
import com.cts.adoptionanalyzer.userapp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserService {

    private UserRepository repo;
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository repo,PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDTO getUserByName(String username){
         return repo.findByUsername(username)
                 .map(x->new UserDTO(x.getId(),x.getUsername(),x.getRole()))
                 .orElseThrow(()->new RecordNotFoundException("User with username "+username+ " not found"));
    }

    public UserDTO updateUserById(Long id, UserDTO dto){

        UserEntity entity = repo.findById(id).orElseThrow(()-> new RecordNotFoundException("Product with id "+id+ " not found"));
        entity.setRole(dto.userRole());
        entity.setUsername(dto.username());
        return Optional.of(repo.save(entity))
                .map(x->new UserDTO(x.getId(),x.getUsername(),x.getRole()))
                .orElseThrow(()->new RecordNotFoundException("User with id "+dto.id()+ " not found"));
    }

    public boolean changePassword(ChangePasswordDTO dto){
        int result =repo.updatePassword(dto.id(),dto.username(),passwordEncoder.encode(dto.password()));
        return result>0;
    }
}
