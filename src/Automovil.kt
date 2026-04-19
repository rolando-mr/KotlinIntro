class Automovil(var marca:String,
                var color:String,
                var CCmotor:Int,
                var modelo: Int) {
    var estadoMotor:Boolean = false
    var RPM:Int=0
    fun mostrarInfo(){
        println("$marca $color $modelo")
    }
    fun encenderMotor(){
        estadoMotor = true
        println("es motor esta encendido, $estadoMotor")
    }
    fun apagarMotor(){
        estadoMotor = false
        println("es motor esta apagado, $estadoMotor")
    }
    fun acelerar(){
        if (estadoMotor){
            RPM=RPM+100
            println("es motor esta encendido correctamente, $RPM")
        }else{
            println("el motor esta apagado")
        }
    }
    fun desacelear(){}

}
fun main(){
    var auto1=Automovil(
        "Toyota",
        "rojo",
        2000,
        2025)
    auto1.mostrarInfo()
    auto1.encenderMotor()
    //auto1.apagarMotor()
    auto1.acelerar()
    auto1.acelerar()
}