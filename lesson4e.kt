// a function to print from n downwards
fun main(){

    num(10)
    namba(30)
}

fun num(n:Int){
    
    var numb=n

    while(numb>=0){
        println("$numb")
        numb--
    }

}
// println("..........")

fun namba(N:Int){
    for(namb in N downTo(0)){
        println("$namb")
    }
}