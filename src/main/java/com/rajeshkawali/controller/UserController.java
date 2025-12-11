package com.rajeshkawali.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rajeshkawali.dto.UserDTO;
import com.rajeshkawali.exception.ResponseStatus;
import com.rajeshkawali.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Rajesh_Kawali
 *
 */
@Slf4j
@RequestMapping("/api")
@Tag(name = "User", description = "User management APIs")
@RestController
public class UserController {

	public static final String CLASS_NAME = UserController.class.getName();

	@Autowired
	private UserService userService;

	@Operation(summary = "Retrieve users", description = "Get all users.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Successful retrieval of users", content = @Content(array = @ArraySchema(schema = @Schema(implementation = UserDTO.class)))),
			@ApiResponse(responseCode = "404", description = "Users not found.", content = { @Content(schema = @Schema()) }) })
	@GetMapping("/v1/user/getAll")
	public List<UserDTO> getAllUsers() {
		String _function = ".getAllUsers";
		log.info(CLASS_NAME + _function + "::ENTER");
		List<UserDTO> users = new ArrayList<>();
		users = userService.getAllUsers();
		log.info(CLASS_NAME + _function + "::EXIT");
		return users;
	}

	@Operation(summary = "Retrieve user", description = "Get user object by specifying its id.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "User details for given id", content = @Content(array = @ArraySchema(schema = @Schema(implementation = UserDTO.class)))),
			@ApiResponse(responseCode = "400", description = "Invalid id supplied", content = {@Content(schema = @Schema()) }),
			@ApiResponse(responseCode = "404", description = "User not found.", content = { @Content(schema = @Schema()) }) })
	@GetMapping("/v1/user/{id}")
	public ResponseEntity<?> userById(@Parameter(description = "User id", required = true) @PathVariable Integer id) {
		String _function = ".userById";
		log.info(CLASS_NAME + _function + "::ENTER");
		log.debug(CLASS_NAME + _function + "::Requested user id: {} ", id);
		UserDTO userDTO = userService.userById(id);
		if (userDTO != null) {
			log.info(CLASS_NAME + _function + "::EXIT");
			return ResponseEntity.status(HttpStatus.OK).body(userDTO);
		} else {
			log.error(CLASS_NAME + _function + "::User not available for given id: {}", id);
			throw ResponseStatus.userNotFound.apply(id);
		}
	}
}
