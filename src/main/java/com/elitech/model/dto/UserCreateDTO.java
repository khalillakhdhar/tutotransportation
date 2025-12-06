package com.elitech.model.dto;

import com.elitech.model.enums.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateDTO extends BaseDTO {
	@NotBlank
	private String nom;
	@NotBlank
	private String prenom;
	@NotBlank
	@Email
	private String email;
	@NotBlank
	@Size(min = 8,max = 20)
	private String password;
	@NotBlank
	
	private String telephone;
	@NotBlank
	private String adresse;
	private Role role;
}
