package org.ldv.sushi_api.model.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.intellij.lang.annotations.Identifier

@Entity
@Table(name = "aliments")
class Aliment(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val alimentId : Long,

    val nom : String,

    @OneToMany(mappedBy = "aliment") // aliment est l'atribut d'AlimentBox
    val alimentBoxes : MutableList<AlimentBox>


) {
}