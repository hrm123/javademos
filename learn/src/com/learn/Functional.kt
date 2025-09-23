package com.learn

object Functional {

    // Kotlin is multi paradigm language - OOP & Functional programming (where functions are also values)

    // normal function
    fun multiplyByTen(arg:Int): Int = arg * 10

    // equivalent function in Functional Programming - generate a anonymous function which is referenced by certain field
    val fp_ten_x_fun = fun (arg:Int): Int { return arg * 10 }
    val fp_ten_x_fun_v2  = { x: Int -> x * 10 } // also called lambda - from Lambda Calculus which formally defines functional programming

    // multi-arg lambdas
    val fp_adder_fn  = { a: Int, b: Int -> a+b }

    // use lambdas to filter a List
    val numbers = listOf<Int>(1,2,3,4)
    val tenx_numbers = numbers.map(fp_ten_x_fun)
    val hundredx_numbers_v1 = numbers.map { x: Int -> x * 100} //preferred syntax
    val hundredx_numbers_v2 = numbers.map { x -> x * 100} // shorthand syntax
    val hundredx_numbers_shortest_syntax = numbers.map { it * 100} // 'it' is the only argument of the lambda

    //filter
    val evenNumbers = numbers.filter { it % 2 == 0 }

    //reduce
    val sum = numbers.reduce { runningSum, x -> runningSum + x }

    //reduce combined with map can even do parallel collections/computations (that is what gave rise to MapReduce paradigm of Apache Spark / Scala)
    val firstEven = numbers.find { it % 2 == 0 } // returns nullable
    val numbersBeforeFirstEvenNumber = numbers.takeWhile { it % 2 != 0 }
    val evenNumberCount = numbers.count { it % 2 != 0 }

    val stringRep = numbers.joinToString("|", "{","}") { it.toString()}


    @JvmStatic
    fun main(args: Array<String>) {
        println(fp_ten_x_fun(10))
    }
}