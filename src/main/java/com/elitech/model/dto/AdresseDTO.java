package com.elitech.model.dto;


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
public class AdresseDTO {
	private long id;
	@NotBlank
	private String rue;
	@NotBlank
	private String ville;
	@NotBlank
	@Size(max = 4)
	private String codePostal;
	private String pays;
}
