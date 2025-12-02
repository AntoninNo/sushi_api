package org.ldv.sushiapi.controller

import org.springframework.core.io.Resource
import org.springframework.core.io.ResourceLoader
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping(path=["/api/image"])
class ImageController(private val resourceLoader: ResourceLoader) {

    @GetMapping("/{imageName}")
    fun getImage(@PathVariable imageName: String): ResponseEntity<Resource> {
        //Récupération de l'image depuis sa source
        val resource = resourceLoader.getResource("classpath:static/images/$imageName.png")
        return if(resource.exists()) {
            ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(resource)

        } else {
            ResponseEntity.notFound().build()
        }

    }
}