package br.com.csc.erpsurfcoapi.service;

import br.com.csc.erpsurfcoapi.entity.UserEntity;
import br.com.csc.erpsurfcoapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }

    public UserEntity getUserById(UUID id){
        return userRepository.findById(id)
                .orElseThrow();
    }

    public UserEntity createUser(UserEntity user){
        return userRepository.save(user);
    }

    public void deleteUser(UUID id){
        userRepository.deleteById(id);
    }
}