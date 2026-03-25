fun main ()  {
    // prices to win points a customers has acquired 

    val points =400
    if (points >=0  && points <= 100 ){
    println("You do not qualify ")
    }
    else if (points >= 101  && points <=400 ) {
        println("You win a smartphone")
    }
    else if (points >= 401  && points <=1000) {
        println("You win a laptop ")
    }
    else if (points >=1001) {
        println("You win a trip to Canada")
    }else {
        println("The points input cannot be negative")
    }
}