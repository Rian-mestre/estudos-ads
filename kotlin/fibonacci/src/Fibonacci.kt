fun main() {
    val regex = Regex("^(?:[2-9]|\\d{2,})$")
    var num: String
    do {
        println("DIGITE UM NUMERO PARA A SEQUENCIA FIBONACCI")
        num = readln()
    }while (!regex.matches(num))
    println(cFibonacci(num.toInt()))
}
fun cFibonacci(n: Int): Int {
    if (n<=1){
        return n
    }
    return cFibonacci(n-1) + cFibonacci(n-2)}

//f(n) = f(n-1) + f(n-1)