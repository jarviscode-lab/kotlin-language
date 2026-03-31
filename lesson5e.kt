fun main(){
    var myanimals=Rabbit()
    myanimals.sleep()
    myanimals.run()

    var animals=Cat()
    animals.meow()

}

open class animal{

    fun sleep(){
        println("The animal can sleep")
    }

}

class Rabbit:animal(){

    fun run(){
        println("The rabbit can run")
    }

}

open class cat{
    fun runs(){
        println("The cat can run")
    }
}
class Cat:cat(){

    fun meow(){
        println("The cat can meow")
    }

}