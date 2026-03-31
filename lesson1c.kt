fun main(){
    // arithmetic operators - subtraction, addition, multiplication, modulus, division

    val num1=80
    val num2=20

    val addition : Int =num1+num2
    println("The sum is ${addition}")

    val subtraction : Int =num1-num2
    println("The difference is ${subtraction}")

    val multiplication : Int =num1*num2
    println("The multiplication is ${multiplication}")
    
    val modulus : Int =num1%num2
    println("The modulus is ${modulus}")
        
    val division : Int =num1/num2
    println("The division is ${division}")

    val principle=500000
    val rate=20
    val time=2

    val interest=(principle*rate*time)/100
    println("The interest is ${interest}")

    val height=1.70
    val weight=75

    val BMI =weight/(height*height)
    println("The BMI is ${BMI}")

}