package com.elitech.model.entities;

import java.util.List;
import java.util.Set;

import com.elitech.model.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Produit extends BaseEntity {
@Column(nullable = false)
private String nom;
private double poids;
private int quantite;
private double prix;
@ManyToMany(mappedBy = "produits")
List<Livraison> livraisons;



}
