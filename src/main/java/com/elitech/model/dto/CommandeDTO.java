package com.elitech.model.dto;

import java.io.ObjectInputFilter.Status;
import java.time.LocalDateTime;

import com.elitech.model.enums.Role;

import jakarta.validation.constraints.FutureOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommandeDTO extends BaseDTO{
	@FutureOrPresent
	LocalDateTime dateCommande;
	Status status;
	private double prix_totale;
}
