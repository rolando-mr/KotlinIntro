class Persona {
    var nombre:String=""
    var edad:Int=0
    constructor(nombre: String, edad:Int)  {
        this.nombre=nombre
        this.edad=edad
    }
    fun mostrarInfo(){
        println("su nombre es $nombre y su edad es $edad" )
    }
}

fun main(){
    val persona1 = Persona("Ana",12)
    persona1.nombre="Anabel" //acc. al atributo nombre
    persona1.mostrarInfo()
    println(persona1.edad)
}