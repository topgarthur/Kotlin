fun main () {
    // students marks scenario 
    // 0-30   failed 
    // 31-50  below average 
    // 51-70 above average 
    // 71-100  excellent 
    
    val marks = 101
    if (marks >=0 && marks <=30){
        println("Failed")
    }else if (marks >=31  &&  marks <=50) {
        println("Below average")
    }else if (marks >=51  && marks <= 70 ){
        println("Above average ")
    }else if (marks >=71  && marks <= 100 ) {
        println("Excellent ")
    }else {
        println("Invalid marks")
    }

}