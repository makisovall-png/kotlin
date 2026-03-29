fun main() {
    val marks = 40

    if (marks >0 && <= 30) {
        println("You failed")
    }
    else if(marks >30 && marks <=50) {
        println("Average")
    }
    else if(marks >50 && marks <=70) {
        println("Above Averege")
    }
    else if(marks >70 && marks <= 100){
        println("You passed")
    }
    else{
        println("Invalid code")
    }
}