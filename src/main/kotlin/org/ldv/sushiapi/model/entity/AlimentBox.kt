package org.ldv.sushi_api.model.entity

import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MapsId
import jakarta.persistence.Table
import org.ldv.sushiapi.model.entity.Box
import org.ldv.sushiapi.model.id.AlimentBoxId


@Entity
@Table(name = "aliments_boxes")
class AlimentBox(
    @EmbeddedId
    val alimentBoxId : AlimentBoxId,

    @ManyToOne
    @MapsId("boxId")
    @JoinColumn(name = "fk_box_id")
    //@JsonBackReference
    val box : Box,

    @ManyToOne
    @MapsId("alimentId")
    @JoinColumn(name = "fk_aliment_id")

    val aliment : Aliment,

    val quantite : Int
) {

}