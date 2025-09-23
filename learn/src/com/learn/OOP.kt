package com.learn


class RobotDog(){
    fun bark(){
        println("click click")
    }
}

object OOP {

    //classes

    abstract class Pet(var name: String , owner : String, val type: String) {
        // open/abstract => can be inherited
        // name and type are properties while owner is private to the class

        // properties = state
        val age = 0

        //functions = behavior
        fun eat(str: String){
            println(str)
        }

        abstract fun walk(): Unit; // fun without implementation

        companion object { // all defined here are Static
            val humanLoveGauranteed = true
        }
    }



    // inheritance

    class Dog(name: String, owner: String, type: String) : Pet(name, owner, type){
        fun bark(){
            println("woof woof")
        }
        override fun walk(){
            println("woof woof")
        }
    }


    // create instance of Pet
    val germanShepherd = Dog( "browny", owner = "Rachael", type = "GermanShepherd")
    val aRobotDog = RobotDog()

    // An inner class (can access members of OOP object)


    // interface
    interface Carnivore {
        fun eat(animal: Pet): Unit
    }

    interface ColdBlooded {

    }

    // inheritance model - any class can inherit from one class only and may be from multiple interfaces

    class Snake(name: String, owner: String, type: String): Pet(name, owner, type), Carnivore, ColdBlooded{
        override fun eat(animal: Pet): Unit {   println("{name} is eating ${animal.name}")}
        override fun walk(): Unit {   println("I dont walk")}
    }

    // singleton
    object aSingleton { // type and only instance of that type in one definition / line
        val aProperty = 42
        fun aMethod(arg: Int): Int{
            return aProperty + arg
        }
    }

    // data classes (Java : records, Scala (was first to arrive at this concept) : case classes)
    data class Person(val name: String, val age: Int) {
        // use 'data' for Person when application uses Person class a lot - passing Person class around, persisting/in-memory storage of Person class etc
        // compiler auto generates hashCode, toString methods
        // copy, destructuring is also provided

    }

    // exceptions
    val mayBeFailure = try{
        //some code that cold cause exception
        "success"
    } catch(e: Exception){
        "some fault error message"
    } finally{
        // code which runs no matter what
    }

    // Generics - similar to Java, Scala, C#, Typescript Generics
    interface MyLinkedList<T> {
        fun head(): T
        fun tail(): T
    }

    val numbers : List<Int> = listOf(1,2,3)



    @JvmStatic
    fun main(args: Array<String>) {
        for (c in 1 until args.size) {
            val str : String = args.get(c)
            germanShepherd.eat(str)

        }
        println(aSingleton.aProperty)
        println(aSingleton.aMethod(1))
        println(Pet.humanLoveGauranteed)

    }


}