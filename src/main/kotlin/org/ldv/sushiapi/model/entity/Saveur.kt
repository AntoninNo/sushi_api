package org.ldv.sushiapi.model.entity

import jakarta.persistence.*

@Entity
@Table(name="saveurs")
class Saveur (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val nom:String,

    @ManyToMany(mappedBy = "saveurs")
    val boxes: MutableSet<Box>
) {
}