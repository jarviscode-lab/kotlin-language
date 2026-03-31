// for loop 
fun main(){

    for(number in 1..10){
        println(number)
    }
    println("...........")


    for(counter in 20..50){
        println("The counter is ${counter}")
    }    
    println("...........")


    // step - to skip
    for(i in 10..50 step 2){
        println("The number is $i")
    }
    println("...........")

    for(num in 50..60 step 1){
        println("The numbers are $num")
    }
    println("...........")


    // printing numbers downwards
    for(numbers in 10 downTo 1){
        println("The number is $numbers")
    }
    println("...........")

    
    // printing numbers if even or odd
    for(namba in 1..20){
        if(namba %2==0){
            println("even")
        }
        else {
            println("odd")
        }
    }
    println("...........")


    
}