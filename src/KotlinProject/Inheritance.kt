package KotlinProject


 open class  father{
     protected var car = "BMW";
  open  fun carName(){
        println(car)
    }
}
class child:father() {
  //  override var car = "Audi";
  override  fun  carName(){
        println(car)
    }
}

fun main() {
    var obj = child();
    obj.carName();
}