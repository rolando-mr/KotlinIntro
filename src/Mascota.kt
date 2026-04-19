
open class Mascota(var nombre:String,
              var edad:Int,
              var peso: Float) {
    open fun mostrarInfo(){
        println( " soy la mascota $nombre y $edad peso $peso")
    }
    open fun hacerSonido(){
        println("Haciendo Ruido.........")
    }



}
class Perro(nombre: String,edad: Int,peso: Float, var tamano: String):
                Mascota(nombre,edad,peso){
    override fun mostrarInfo(){
        super.mostrarInfo()
        println( "el tamano es : $tamano")
    }
    override fun hacerSonido(){
        println("Guau.Guau.Guau...")
    }
    fun olfatear(){
        println(" estoy olfateando la basura...")
    }

}
class Gato(nombre: String,edad: Int,peso: Float,var color: String):
    Mascota(nombre,edad,peso){
    override fun mostrarInfo(){
        super.mostrarInfo()
        println(" el color es: $color")
    }
    override fun hacerSonido(){
        println("miau..miau..miau..")
    }
    fun cazar(){
        println("cazando un raton")
    }
}
fun main(){
    val michi=Gato("michi",2,3.5F,"negro")
    var rocko=Perro("Rocko",2,15.5F,"mediano")
    rocko.mostrarInfo()
    rocko.hacerSonido()
    rocko.olfatear()
    michi.hacerSonido()
}
