package KotlinProject



class OOPS {

    private var a = 2;
    fun returnHalf(c:Int):Int{
        return c/a ;
    }
}

fun main() {

    var obj = OOPS();
   println( obj.returnHalf(20))



}