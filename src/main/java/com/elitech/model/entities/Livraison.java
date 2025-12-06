package com.elitech.model.entities;

import java.time.LocalDateTime;
import java.util.List;

import com.elitech.model.BaseEntity;
import com.elitech.model.EtatLivraison;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Livraison extends BaseEntity{
LocalDateTime date;
EtatLivraison etatLivraison;
@ManyToOne(optional = false)
Livreur livreur;
@OneToOne(cascade = CascadeType.ALL)
Commande commande;
@ManyToMany(cascade = {CascadeType.MERGE,CascadeType.PERSIST})
private List<Produit> produits;
}
