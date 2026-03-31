fun main(){
    var myarea=Circle()
    myarea.area()

}

class Circle{
    var radius=14

    fun area(){
        var product=22/7 * radius * radius

        println("The area is $product")
    }

}