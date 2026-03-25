fun main () {
    // when statements 
    val marks = 78
    when (marks ) {
        in 0..30 ->println("You failed")
        in 31..50 ->println("Below average  ")
        in 51..70 -> println("Above average")
        in 71..100 -> println("Excellent")
    else ->println("Invalid marks")
    }
}