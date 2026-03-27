fun main() {

    // =========================
    // PART 1: SIMPLE IF
    // =========================
    // "if" runs code only when condition is TRUE

    val age = 18

    if (age >= 18) {
        println("You are an adult")
    }


    // =========================
    // PART 2: IF - ELSE
    // =========================
    // Runs one block if true, another if false

    val number = 10

    if (number > 0) {
        println("Number is positive")
    } else {
        println("Number is zero or negative")
    }


    // =========================
    // PART 3: IF - ELSE IF - ELSE
    // =========================
    // Used when you have multiple conditions

    val marks = 75

    if (marks >= 80) {
        println("Grade A")
    } else if (marks >= 60) {
        println("Grade B")
    } else if (marks >= 40) {
        println("Grade C")
    } else {
        println("Fail")
    }


    // =========================
    // PART 4: USING BOOLEAN
    // =========================

    val isRaining = true

    if (isRaining) {
        println("Carry an umbrella")
    } else {
        println("No umbrella needed")
    }


    // =========================
    // PART 5: PRACTICE
    // =========================
    println("\n=== PRACTICE ===")

    // QUESTION 1
    val temp = 30

    if (temp > 25) {
        println("Hot")
    } else {
        println("Cool")
    }


    // QUESTION 2
    val score = 50

    if (score >= 50) {
        println("Pass")
    } else {
        println("Fail")
    }


    // QUESTION 3
    val num = -5

    if (num > 0) {
        println("Positive")
    } else if (num < 0) {
        println("Negative")
    } else {
        println("Zero")
    }


    // =========================
    // FINAL CHALLENGE
    // =========================
    // Try yourself:
    // 1. Create a variable "age"
    // 2. If age >= 18 → print "Allowed"
    // 3. Else → print "Not allowed"

}