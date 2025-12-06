package com.elitech.model.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Livreur extends User{
	private Boolean disponible;
	@OneToMany(mappedBy = "livreur")
	private List<Livraison> livraisons;

}
