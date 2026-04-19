fun main(){
    /*println("Hello World") // print con salto de linea
    print("Hello World \n")//print con salto de linea
    print("hola mundo")*/

    println("hola soy rolando")
    //tipos Numericos
    var entero:Int
    var enteroLargo:Long=1234567899999L
    var doblepresision: Double=23.43556567879876435
    var flotante: Float=2.456567f
    val constante: Double=3.14159265358979
    entero= 1345

    println(entero)
    println(enteroLargo)
    println(doblepresision)
    println(flotante)
    println(constante)

    //TEXTO
    var cadena: String="esto es una cadena"
    var caracter: Char='A'
    val cadenaConst="esto es una constante"
    println(cadena)
    println(caracter)
    println(cadenaConst)

    //BOOLEANO
    var verdadero: Boolean= true
    var falso: Boolean= false
    println(verdadero)
    println(falso)

    //INFERENCIA
    var precio =1.2345678
    var precio2: Float

    //Opreaciones Aritmeticas (+,-,*,/, %)
    println(5+7)
    println(5-7)
    println(5*7)
    println(15/7) //division entera
    println(15.0/7.0) //division con decimales
    println(5%7)

    var a=12
    var b=8
    println(a+b)
    var resto=a-b
    println(resto)

    println("hola"=="hola")// true
    println("hola"!="hola")// false
    println( 123>12)


    // operadores logicos
    // && AND
    //|| OR
    // !
    println(false&&true)
    println(false||true)
    println(!false)

    ////////////////////////////////////////
    /*print("introduzca el dato: ")
    var numero = readln().toFloat()
    println(numero*2)*/

    var edad = 60 //si > 18 joven, si > 60 es adulto mayor
    if (edad >=18 && edad<=60){
        println("es joven")
    }
    else if(edad > 60 ){
        println("es un adulto mayor")
    } else{
        println("no se cumple ninguna las condiciones")
    }
    /*print("indroduzca su salario")
    var salario = readln().toDouble()

    val mensaje = if (salario >= 3300) "salario bueno " else "salario minimo"

    println(mensaje)*/
    var numero=2000 //#5
    when(numero){
       in 1..4 ->{ println("caso 1")}
        in 1000..2000 ->{ println("caso 2")}
        in 2000..5000 ->{ println("caso 3")}
        else -> {println("numero no valido")}
    }

    edad =45
    val tipo = when (edad) {

        in 0..12 -> "niño"

        in 13..17 -> "adolescente"

        in 18..65 -> "adulto"

        else -> "adulto mayor"
}
    println(tipo)

    for (i in  1..10){
        print("hola\n")
    }

    //ejercicio 1
    print("introduzca su edad: ")
    var edad1=23 //"23"

    if (edad1>=18) {
        println("es mayor de edad")
    } else{
        println("es menor de edad")
    }
    //ejercico #2
    val pswd="a1234567"
    var contrasena="qwertyuiu"//readln().lowercase()
    if (pswd==contrasena){
        println("contrasena correcta ")
    }else{
        println("contrasena incorrecta ")
    }

    /*var edad2=readln().toInt()
    var salario=readln().toInt()
    if (edad2>=16 && salario>=1000.0){
        println("debe tributar")
    }else{
        println("no debe tributar")
    }*/
    for(i in 0..10 step 2){
        println(i)
    }
    println("------------------------")

    for(j in 10 downTo 0 step 3){
        println(j)
    }
println("-------------------")
    for (k in 1 until 5) {
        println(k)
    }

    var nombre="Rolando"
    for (caracter in nombre){
        println(caracter)
    }


    //ciclo while
    var contador=0
    while(contador <= 100){
        println(contador)
        contador=contador+1
    }


    var num=5
    for (i in 1..10){
        var resultado=i*num
        println("$num x $i = $resultado")
    }

    
    var resultado=0
    for (i in 1 ..100){
        resultado=resultado+i
    }
    println(resultado)


}


