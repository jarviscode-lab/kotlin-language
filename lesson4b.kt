fun main(){

    add()
    subtract()
    division()
    multiply()
    module()
    simple_interest()
    BMI()
}

// function to add 2 numbers
fun add(){
    var num1=80
    var num2=20
    var sum=num1 + num2
    println("The sum is $sum")
}

// function to subtract 2 numbers
fun subtract(){
    var num1=250
    var num2=50
    var difference=num1 - num2
    println("The differnce is $difference")
}

// function to divide 2 numbers
fun division(){
    var num1=150
    var num2=50
    var divide=num1 / num2
    println("The division is $divide")
}

// function to multiply 2 numbers
fun multiply(){
    var num1=80
    var num2=20
    var multiplication=num1 * num2
    println("The product is $multiplication")
}

// function to find the modulus
fun module(){
    var num1=100
    var num2=2
    var modulus=num1 % num2
    println("The module is $modulus")
}

// function to find simple interest
fun simple_interest(){
    var principal=500000
    var rate=50
    var time=2
    var interest=(principal * rate * time)/100
    println("The interest is $interest")
}

// function to find BMI
fun BMI(){
    var weight=70
    var height=1.75
    var bodymassindex=weight/(height*height)
    println("The BMI is $bodymassindex")
}
