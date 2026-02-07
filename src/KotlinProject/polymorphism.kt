package KotlinProject

 open class  A{
     fun hello1(){
         println("hello iam from base class")
     }
     fun Add(a:Int, b:Int):Int{
         hello1()
         return a+b;
     }
 }

class B:A(){
    fun  hello(){
        println("Iam from drive class")
    }
    fun Add(a:Int, b:Int,c:Int):Int{
        hello()
        return a+b+c;
    }
}

fun main(){
    var obj = B();
   var ans =  obj.Add(10,20,30);
   println(ans)
}