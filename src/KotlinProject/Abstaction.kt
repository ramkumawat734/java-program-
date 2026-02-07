package KotlinProject


 abstract  class A1{

     abstract fun hello();
     fun hello1(){
         println("iam hello1 from abstract class")
     }
}
class b1:A1(){
    override fun hello() {
       println("iam hello of abstract class")
    }
}

fun main() {
    var obj = b1();
    obj.hello1();
    obj.hello()
}