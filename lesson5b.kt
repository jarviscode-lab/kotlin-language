fun main(){
    var myobject=Square()
    myobject.area()
}

class Square{
    var side1=5
    var side2=5
    fun area(){

        var product = side1*side2
        println("The area is equal to $product")
        println("..........")

        var perimeter = (side1 * side2)*2
        println("The perimeter is $perimeter")
        println("..........")


    }
}