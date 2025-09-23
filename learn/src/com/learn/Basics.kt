package com.learn

object Basics {
    @JvmStatic
    fun main(args: Array<String>) { // entry point to JVM application
        //define value - Kotlin is statically/compile-time typed language
        val meaningOfLife: Int = 42 // val's are constant/immutable/read-only
        val meaninfOfLife_v2 = 42 // no need to explicitly declare 'type' since Kotlin does type inference

        var objectiveInLife = 32 // var's are changeable
        objectiveInLife = 38

        // standard types  : Int, Boolean, Char, Short (2 byte), Long (8 byte), Float (decimal 4 byte), Double  (decimal  8 byte), String

        val aString = "Kotlin is awesome"
        val  aChar  = 'a'

        val aCombinedString = "Kotlin" + " " + "is" + " " +  "awesome"
        val aTemplate = "The meaning of life is $meaningOfLife"

        //expressions : structures that can be reduced to a value
        val anExpression = 1 + 2
        val aCondition = 1> 2
        if (aCondition) {

        } else {

        }

        val anIfExpression =  if (aCondition) 42 else 99 //equivalent of ternary expression ?

        // when expressions - 'switch on steroids'

        when(meaningOfLife) {
            42 -> println("the meaning of life from HGG")
            43 -> println("not the meaning of life")
            else -> println("something else")
        }

        val xyz = when(meaningOfLife) {
            42 -> "HGG"
            43 -> "Quite close"
            else -> "something else"
        }

        // looping
        println("inclusive range 1-10")
        for (i in 1..10) {
            // do whatever you want
        }

        // ranges 1..10 (inclusive), 1..<10 (exclusive), 1 until 10 (exclusive), 1..10 step 2, 10 down to 1

        //while loop
        var i = 0
        while( i++ <= 10){
            //do something
        }
        do{
            //do something
        } while(i-->0)


        //functions

        fun concatenateStrings(aStr : String, count: Int): String{
            var result = ""
            for(c in 1..count){
                result += aStr
            }
            return result
        }

        //single-expr function syntax
        fun combineStrings(strA : String, strB: String): String  = "$strA----$strB"

        // Unit = void in other languages
        fun functionReturnsVoid(): Unit {

        }





    }
}