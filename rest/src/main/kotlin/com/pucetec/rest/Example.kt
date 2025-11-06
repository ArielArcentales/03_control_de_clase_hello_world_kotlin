package com.pucetec.rest

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class Example {

    val square: Square = Square().apply {
        sidesNumber = 4
        anotherThing = 6
    }

    val triangule: Triangule = Triangule().apply { sidesNumber = 3 }

    //constante que no va a cambiar su valor
    val inmutableVariable: Int = 0

    // variable que si puede cmabiar luego
    var variable: String = "algo"
    var booleanNumber: Boolean = false
    var floatNumber: Float = 0.0F
    var longVariable: Long =  0L

    @GetMapping("/hello")
    fun hello(): String{
        return "Hello Word"
    }

    @GetMapping("/square")
    fun square(): GeometricForm{
        return square()
    }
}

open class GeometricForm {
    var sidesNumber: Int = 0
}

class Square: GeometricForm() {
    var anotherThing: Int = 2
}

class Triangule: GeometricForm() {}