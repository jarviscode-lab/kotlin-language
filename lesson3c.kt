fun main(){

    // arrays - a collection of items enclosed in []
    val numbers=arrayOf(1,2,3,4,5)
    println(numbers[0])
    println(numbers[4])

    // lists all numbers
    println(numbers.joinToString()) //converts object to string

    // updating 10 to 50
    val num=arrayOf(10,20,30,40)
    num[0]=50
    println(num.joinToString())
    
}