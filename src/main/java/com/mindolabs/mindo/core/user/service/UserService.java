package com.mindolabs.mindo.core.user.service;

import com.mindolabs.mindo.core.common.exception.ConflictException;
import com.mindolabs.mindo.core.common.exception.NotFoundException;
import com.mindolabs.mindo.core.common.mail.MailService;
import com.mindolabs.mindo.core.common.util.StringUtil;
import com.mindolabs.mindo.core.user.dto.CreateUserDTO;
import com.mindolabs.mindo.core.user.dto.UserDataDTO;
import com.mindolabs.mindo.core.user.model.User;
import com.mindolabs.mindo.core.user.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final MailService mailService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, MailService mailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailService = mailService;
    }

    public UserDataDTO addUser(CreateUserDTO userData) {
        String defaultPassword = StringUtil.generateBase62(10);

        User user = User.builder()
                .name(userData.getName())
                .roles(userData.getRoles())
                .email(userData.getEmail())
                .pwdHash(passwordEncoder.encode(defaultPassword))
                .build();

        mailService.sendEmail(user.getEmail(), "Mindo account created", "Here's your login password '" + defaultPassword + "', kindly reset it as soon as possible");

        try {
            user = this.userRepository.insert(user);
        } catch (DuplicateKeyException ex) {
            throw new ConflictException("user with email already exist");
        }

        return mapUserToUserDataDTO(user);
    }

    public UserDataDTO getUserById(String id) {
        User user = this.userRepository.findById(new ObjectId(id)).orElseThrow(()
                -> new NotFoundException("user not found"));

        return mapUserToUserDataDTO(user);
    }

    public List<UserDataDTO> getAllUsers() {
        return this.userRepository.findAll().stream()
                .map(this::mapUserToUserDataDTO)
                .toList();
    }

    public void deleteUserById(String id) {
        this.userRepository.deleteById(new ObjectId(id));
    }

    public User findByEmail(String email) {
        return this.userRepository.findByEmail(email).orElseThrow(()
                -> new NotFoundException("user not found"));
    }

    public UserDataDTO mapUserToUserDataDTO(User user) {
        return UserDataDTO.builder()
                .id(user.getId().toHexString())
                .name(user.getName())
                .email(user.getEmail())
                .roles(user.getRoles())
                .createdAt(user.getCreatedAt())
                .createdBy(user.getCreatedBy())
                .updatedAt(user.getUpdatedAt())
                .updatedBy(user.getUpdatedBy())
                .build();
    }
}
