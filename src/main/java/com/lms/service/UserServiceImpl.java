package com.lms.service;

import com.lms.dto.UserDTO;
import com.lms.entity.User;
import com.lms.exception.LmsException;
import com.lms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service("userService")
@Transactional
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ApiService apiService;

    @Override
    public void addUser(UserDTO userDTO) throws LmsException {
        Optional <User> opt = userRepository.findByEmail(userDTO.getEmail());
        if(opt.isPresent()){
            throw new LmsException("USER_ALREADY_EXISTS");
        }
        userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        Long profileId = apiService.addProfile(userDTO);
        System.out.println(profileId);
        userDTO.setProfileId(profileId);
        userRepository.save(userDTO.toEntity());
    }

    @Override
    public UserDTO loginUser(UserDTO userDTO) throws LmsException{
        User user = userRepository.findByEmail(userDTO.getEmail()).orElseThrow(()->new LmsException("USER_NOT_FOUND"));
        if(!passwordEncoder.matches(userDTO.getPassword(), user.getPassword())) {
            throw new LmsException("INVALID_CREDENTIALS");
        }
        user.setPassword(null);
        return user.toDTO();
    }

    @Override
    public UserDTO getUserById(Long id) throws LmsException {
        return userRepository.findById(id).orElseThrow(()->new LmsException("USER_NOT_FOUND")).toDTO();
    }

    @Override
    public void updateUser(UserDTO userDTO) {

    }

    @Override
    public UserDTO getUser(String email) throws LmsException {
        return userRepository.findByEmail(email).orElseThrow(()->new LmsException("USER_NOT_FOUND")).toDTO();
    }
}
