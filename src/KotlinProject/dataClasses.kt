package KotlinProject

 data  class ram(var  Name:String, var pass:Int){

}

fun main() {
    var obj = ram("Ram",12334);
//     println(obj.toString())
    var obj1 = obj.copy();
    obj1.Name ="shyam"
    println(obj1.toString())
    println(obj.toString())
}
