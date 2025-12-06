package com.elitech.model.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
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
public class Adresse {
@Id
private long id;
private String rue;
private String ville;
private String codePostal;
private String pays;
@OneToOne(cascade = CascadeType.ALL)
@MapsId
@JoinColumn(name = "userid")
private User user;
}
