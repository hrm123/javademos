package com.learn

object Collections {

    // lists, arrays, set, maps, etc

    val listOfInts : List<Int> = listOf(1,2,3) // immutable list of integers
    // List methods/properties - get(index), [index], size, indexOf(aPotentialElementOfList), contains(aPotentialElementOfList), subList(inclusive, exclusive)
    // List methods/properties - plus(element_to_be_added),

    val mutableListOfInts = mutableListOf(1,2,3) // mutable list - set(index) = value,

    // arrays - map to JVM arrays => map to OS arrays => very fast
    val arrayOfInts = arrayOf(1,2,3) // mutable

    // sets - cannot contain duplicates, order cannot be guaranteed
    var aSet = setOf(1,2,3,4,1,2,3) // immutable set -  will result only in set {1,2,3,4} though may be in any order
    // set functions - contains(potential_element_of_set) / potential_element_of_set in aSet / plus(new_element) /
    // set functions - minus(an_element_of_set) /

    var aMutableSet = mutableSetOf(1,2,3,4,1,2,3)

    // maps - key-value pairs - similar to c# dictionary, Python Object, Java/Scala Maps, Javascript Object
    // map methods - contains(potential_key_value), potential_key_value in phoneBook, get(potential_key_value)
    var aPhoneBook = mapOf<String, Int>(
        Pair("abc", 21),
        Pair("def", 22),
        "ghi" to 23
    )

    @JvmStatic
    fun main(args: Array<String>) {

    }
}