package com.rajeshkawali.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rajeshkawali.dto.UserDTO;
import com.rajeshkawali.entity.User;
import com.rajeshkawali.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Rajesh_Kawali
 *
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {

	public static final String CLASS_NAME = UserServiceImpl.class.getName();

	@Autowired
	private UserRepository userRepository;

	@Override
	public List<UserDTO> getAllUsers() {
		String _function = ".getAllUsers";
		log.info(CLASS_NAME + _function + "::ENTER");
		List<UserDTO> users = new ArrayList<>();
		try {
			userRepository.findAll().forEach(user -> users.add(mapToDto(user)));
			log.debug(CLASS_NAME + _function + "::Response size is: {}", users.size());
		} catch (Exception e) {
			log.error(CLASS_NAME + _function + "::Exception occurred: {}", e.getMessage());
		}
		log.info(CLASS_NAME + _function + "::EXIT");
		return users;
	}

	@Override
	public UserDTO userById(Integer id) {
		String _function = ".userById";
		log.info(CLASS_NAME + _function + "::ENTER");
		UserDTO userDTO = null;
		try {
			Optional<User> userOptional = userRepository.findById(id);
			if (userOptional.isPresent()) {
				userDTO = mapToDto(userOptional.get());
				log.debug(CLASS_NAME + _function + "::Response is: {}", userDTO);
			}
		} catch (Exception e) {
			log.error(CLASS_NAME + _function + "::Exception occurred: {}", e.getMessage());
		}
		log.info(CLASS_NAME + _function + "::EXIT");
		return userDTO;
	}

	private UserDTO mapToDto(User user) {
		if (user == null) {
			return null;
		}
		return UserDTO.builder()
				.id(user.getId())
				.firstName(user.getFirstname())
				.lastName(user.getLastname())
				.email(user.getEmail())
				.role(user.getRole())
				.build();
	}
}
