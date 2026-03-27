fun main() {

    // =========================
    // SCENARIO 1: VOTING SYSTEM
    // =========================
    println("=== VOTING CHECK ===")

    print("Enter your age: ")
    val age = readLine()!!.toInt()   // takes input and converts to number

    if (age >= 18) {
        println("You can vote")
    } else {
        println("You cannot vote")
    }


    // =========================
    // SCENARIO 2: LOGIN SYSTEM
    // =========================
    println("\n=== LOGIN SYSTEM ===")

    val correctPassword = "1234"

    print("Enter password: ")
    val password = readLine()

    if (password == correctPassword) {
        println("Login successful")
    } else {
        println("Wrong password")
    }


    // =========================
    // SCENARIO 3: NUMBER CHECK
    // =========================
    println("\n=== NUMBER CHECK ===")

    print("Enter a number: ")
    val number = readLine()!!.toInt()

    if (number > 0) {
        println("Positive number")
    } else if (number < 0) {
        println("Negative number")
    } else {
        println("Zero")
    }


    // =========================
    // SCENARIO 4: SIMPLE GRADING
    // =========================
    println("\n=== GRADING SYSTEM ===")

    print("Enter your marks: ")
    val marks = readLine()!!.toInt()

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
    // SCENARIO 5: EVEN OR ODD
    // =========================
    println("\n=== EVEN OR ODD ===")

    print("Enter a number: ")
    val num = readLine()!!.toInt()

    if (num % 2 == 0) {
        println("Even number")
    } else {
        println("Odd number")
    }


    // =========================
    // FINAL CHALLENGE
    // =========================
    // Try yourself:
    // 1. Ask user for age
    // 2. If age >= 18 AND age <= 35 → print "Youth voter"
    // 3. Else → print "Regular voter"

}