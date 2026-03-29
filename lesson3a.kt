fun main() {
    //For loop ->it is used to execute a code/statement a number of times until a condition is met
    for(number in 1 .. 10){
        println("The count is: $number")
    }
    println("===================")

    //create a for loop that is able to print from 50 to 65
    for(number in 50 .. 65){
        println("The count is: $number")
    }
    
    println("==========================")

    for (x in 20 ..40 step 2){
        println(x)
    }
    println("==========================")

    //below we find odd numbers in a given range 
    for (x in 20 .. 30){
        if(x % 2 != 0){
            println(x)
        }
    }
    
    println("==================")
    // By use of a for loop, generate the multiplication table for 5 from 1 to 5
    for (i in 1 ..5 ){
        val result = 5 * i 
        println("5 * $i = $result")
    }

    println("==================")
    //Create a program that is able to find the factorial of number five
    val number = 5
    var factorial = 1L
    for (z in 1 ..number){
        factorial *= z
    }
    println("Factorial of $number is: $factorial")
}
//Check on the difference between local variables and global variables