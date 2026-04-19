
fun main() {
    imprimir()
    mostarNombre("rolando")
    var resultado=esPar(56)
    println(resultado)
    println(sumar(3,1))
}

fun imprimir(){
    println("esto es una funcion")
}
fun mostarNombre(nombre: String="sin nombre"){
    println("su nombre es: $nombre")
}

fun esPar(numero: Int): Boolean{
    if (numero%2==0){
        return true
    }else{
        return false
    }
}

fun sumar(a: Int, b: Int): Int = a + b
