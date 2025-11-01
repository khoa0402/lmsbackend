package com.lms.service;

import com.lms.dto.UserDTO;
import com.lms.exception.LmsException;

public interface UserService {
    public void addUser(UserDTO userDTO) throws LmsException;
    public UserDTO loginUser(UserDTO userDTO) throws LmsException;
    public UserDTO getUserById(Long id) throws LmsException;
    public void updateUser(UserDTO userDTO);
    public UserDTO getUser(String email) throws LmsException;
}
