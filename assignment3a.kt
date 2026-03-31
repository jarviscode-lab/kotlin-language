fun main(){

    var myObject=Manager()
    myObject.managing()
  

   

}

open class Manager{
    fun managing(){
        println("Manages the company")
    }
}
class Employee:Manager(){
    fun Working(){
        println("Works for the company under manager directions")
    }
}
