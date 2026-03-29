fun main() {
    val points = 650

    println("Customer Points: $points")

    if(points > 0 && points <= 100) {
        println("You do not qualify")
    }
    else if (points >101 && points <=400){
        println("You win a smartphone")
    }
    else if (points >401 && points < 1000){
        println("You win a Laptop")
    }
    else if (points  >= 1000) {
        println("You win a Trip to Canada")
    }
    else{
        println("Invalid points entered")
    }
}