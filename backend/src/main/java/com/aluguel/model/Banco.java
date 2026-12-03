package com.aluguel.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** Agente do tipo banco: o unico que concede contratos de credito. */
@Entity
@DiscriminatorValue("BANCO")
public class Banco extends Agente {
}
