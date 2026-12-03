package com.aluguel.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** Agente do tipo empresa. */
@Entity
@DiscriminatorValue("EMPRESA")
public class Empresa extends Agente {
}
