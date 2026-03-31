// OOP - object oriented programming
// The way to organise code by use of objects
fun main(){
    var myobject = Person()
    myobject.eat()
    myobject.speak()
    myobject.walk()

}

class Person{

    // state of class person
    var name="Joe"
    var age=20

    // behaviours or functions or methods
    fun speak(){
        println("The person $name can speak")
        println("..........")
    }

    fun eat(){
        println("The person $name can eat and is $age years old")
        println("..........")
    }

    fun walk(){
        println("The person $name can walk")
        println("..........")
    }

}