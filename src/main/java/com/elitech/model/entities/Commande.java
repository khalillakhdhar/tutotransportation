package com.elitech.model.entities;

import java.io.ObjectInputFilter.Status;
import java.time.LocalDateTime;

import com.elitech.model.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Commande  extends BaseEntity{
	LocalDateTime dateCommande;
	Status status;
	private double prix_totale;
	@OneToOne(mappedBy = "commande")
	private Livraison livraison;
	@ManyToOne(optional = false)
	private User user;
	@PrePersist
	public void init()
	{
		dateCommande=LocalDateTime.now();
	}
	
}
