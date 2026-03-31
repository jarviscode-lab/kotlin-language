fun main(){

    addition(80,20)
    subtract(150,20)
    divide(400,20)
    multiply(40,40)
    module(175,3)
    simpleinterest(400000,20,4)
    bmi(75,170)
    l()
    
}

fun addition(numba1:Int,numb2:Int){
    var sum=numba1 + numb2
    println("The sum is $sum")
}

fun subtract(n1:Int,n2:Int){
    var dif=n1 - n2
    println("The difference is $dif")
}

fun divide(no1:Int, no2:Int){
    var divi=no1 / no2
    println("The division is $divi")
}

fun multiply(nambari1:Int, nambari2:Int){
    var times=nambari1 * nambari2
    println("The product is $times")
}

fun module(nu1:Int,nu2:Int){
    var modu=nu1 % nu2
    println("The modulus is $modu")
}    

fun simpleinterest(principal:Int,rate:Int,time:Int){
    var interest = principal * rate * time
    println("The interest is $interest")
}

fun bmi(weight:Int,height:Int){
    var BodyMassIndex = weight / (height * height)
    println("The BMI is $BodyMassIndex")
}

// prints letters A-Z
fun l(){
    for (l in 'A'..'Z') {
        println("$l")
    }
}