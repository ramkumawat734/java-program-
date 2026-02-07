package KotlinProject


 enum  class color{
     red,
     blue,
     green
 }

fun main() {
    var  value = color.values()
    value.forEach { println(it.toString()) }
}