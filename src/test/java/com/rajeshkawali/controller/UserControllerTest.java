package com.rajeshkawali.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.web.server.ResponseStatusException;

import com.rajeshkawali.dto.UserDTO;
import com.rajeshkawali.entity.Role;
import com.rajeshkawali.service.UserService;

/**
 * @author Rajesh_Kawali
 * 
 */
@ExtendWith({ SpringExtension.class, MockitoExtension.class })
@WithMockUser(username = "admin", roles = { "ADMIN" })
public class UserControllerTest {

	@Mock
	private UserService userService;

	@InjectMocks
	private UserController userController;

	@Test
	public void testGetAllUsers() {
		List<UserDTO> users = Arrays.asList(UserDTO.builder().id(1).firstName("Admin").lastName("User")
				.email("admin@mail.com").role(Role.ADMIN).build());
		when(userService.getAllUsers()).thenReturn(users);
		List<UserDTO> response = userController.getAllUsers();
		assertEquals(1, response.size());
	}

	@Test
	public void testUserByIdFound() {
		UserDTO user = UserDTO.builder().id(1).firstName("Admin").lastName("User").email("admin@mail.com")
				.role(Role.ADMIN).build();
		when(userService.userById(1)).thenReturn(user);
		ResponseEntity<?> responseEntity = userController.userById(1);
		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
	}

	@Test
	public void testUserByIdNotFound() {
		when(userService.userById(2)).thenReturn(null);
		assertThrows(ResponseStatusException.class, () -> userController.userById(2));
	}
}
