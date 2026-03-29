//1. Using if statements or when statement, create a program to find if given year is leap or not 

fun main() {
    val year = 2024
    if(isLeapyear(year)) {
        println("$year is a leap year")
    }
    else{
        println("$year is not a leap year")
    }
}
//2. Using if statements check if a given number is ODD or Even
fun main() {
    val num = 15
    checkOddEven(num)
}
// Research on the looping structures in kotlin, how to create an array in kotli
//For loop
//While loop
var i = 0
while(i < 5) {
    println(i)
    i++
}
//Do while loop
val i = 0
do {
    println(i)
    i++
} while (i < 5)
