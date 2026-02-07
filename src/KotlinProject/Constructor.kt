
class  AddTwoNumber{

    var a:Int ?= null;
    var b:Int ?= null;

    constructor(_a:Int =10 , _b:Int=10){
        a = _a;
        b=_b;
    }
    constructor( name:String){
        println(name)
    }
    fun addtion(){
        println(a!!+b!!);
    }
}

fun main() {

    val obj  = AddTwoNumber("Ram");
//    obj.addtion()
}