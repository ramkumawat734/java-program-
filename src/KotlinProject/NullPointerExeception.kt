package KotlinProject

import kotlin.concurrent.timerTask

fun main() {
// null pointer exeption

//    var x:String ?=null;
//    print(x)

//    var x :Int ?=null;
//    println(x);
//
//    var name:String?=null
//    print(name?.length)

//    var name:String?=null;
//    print(name!!.length)

    println(task(10,20));
//     println(task());
}

//fun task(){
//    print("my calling from task function")
//}

//fun task() : String{
//    return "yes iam calling from task fun"
//}

fun task(a:Int , b:Int):Int{
  return a+b;
}