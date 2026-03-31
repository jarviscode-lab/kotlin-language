// use of if statement or when statement to create a program to find if given year is leap or not
fun main(){
    
    var year=2021

    if(year%4==0){
        println("It is a leap year")
    }
    else {
        println("Not leap")
    }


    val yr = 2020
    val result = when {
        yr % 4 == 0 -> ("A Leap Year")
        else -> ("Not leap")
    }
    println(result)






    // use of if statement to check if a given number is ODD or EVEN
    var num=3
    if(num%3==0){
        println("odd number")
    }
    else{
        println("even number")
    }

    val number=2
    when{
        (number %2==0) ->println("even number")
        else -> println("odd number")
    }




}