package com.learn

object Features {

    // nullable
    data class Developer(val name: String, val favLanguage: String){

    }

    val maybeDeveloper : Developer? = null // '?' can be used on Types that are nullable
    val devName : String? = maybeDeveloper?.name // here '?' makes sure there is no crash in case maybeDeveloper is null
    val devNameWithDefault : String? = maybeDeveloper?.name ?: "No Developer"

    // special methods & operators

    data class Person(val name: String, val age: Int){
        infix fun likes(movie : String){ // infix can be added to one argument methods to make the call to these methods look like plain English
            "$name say: I Like $movie"
        }
    }

    val xyz = Person("xyz",99)
    val xyzStates = xyz.likes("abc")
    val xyzStatement = xyz likes "abc"

    class ComplexNumber(var real: Double, var imaginary: Double){
        // operator
        operator fun plus(other : ComplexNumber) : ComplexNumber{ // infix can be added to one argument methods to make the call to these methods look like plain English
            return ComplexNumber(real + other.real, imaginary + other.imaginary)
        }

        operator fun get(index: Int): Double =  when (index) { 0 -> real 1-> imaginary else -> throw IllegalArgumentException("$index invalid")}
    }

    val a = ComplexNumber(2.0, 2.0)
    val b = ComplexNumber(1.0, 1.0)
    val add = a.plus(b)
    val addOncemore = a + b
    val a_real = a.get(0)
    val a_imaginary = a[1]

    //extensions - add new methods to existing types outside of their class definition
    fun Int.repeat(times : Int, aString: String) : String { // add new method repeat on Int type
        var result = ""
        for (x in 1 until times ){
            result += aString
        }
        return result
    }

    @JvmStatic
    fun main(args: Array<String>) {

    }
}