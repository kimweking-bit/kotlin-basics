fun main() {

    // =========================
    // PART 1: BASIC NUMBERS
    // =========================
    val a = 10
    val b = 5

    println("=== BASIC OPERATORS ===")

    // Arithmetic (math)
    println("a + b = ${a + b}")   // 15
    println("a - b = ${a - b}")   // 5
    println("a * b = ${a * b}")   // 50
    println("a / b = ${a / b}")   // 2


    // =========================
    // PART 2: COMPARISON
    // =========================
    // Gives true or false

    println("\n=== COMPARISON ===")
    println("a == b → ${a == b}")  // false
    println("a > b → ${a > b}")    // true
    println("a < b → ${a < b}")    // false


    // =========================
    // PART 3: CHANGE VALUES
    // =========================
    println("\n=== CHANGE VALUES ===")

    var x = 5
    println("Start x = $x")

    x = x + 2
    println("x + 2 = $x")  // 7

    x = x - 1
    println("x - 1 = $x")  // 6


    // =========================
    // PART 4: SHORTCUT OPERATORS
    // =========================
    println("\n=== SHORTCUTS ===")

    x += 3   // same as x = x + 3
    println("x += 3 → $x")

    x -= 2
    println("x -= 2 → $x")


    // =========================
    // PART 5: +1 and -1
    // =========================
    println("\n=== INCREMENT ===")

    var y = 3
    println("Start y = $y")

    y++
    println("y++ → $y")  // 4

    y--
    println("y-- → $y")  // 3


    // =========================
    // PART 6: LOGIC (TRUE/FALSE)
    // =========================
    println("\n=== LOGIC ===")

    val isHot = true
    val isCold = false

    println("true AND false → ${isHot && isCold}")  // false
    println("true OR false → ${isHot || isCold}")   // true


    // =========================
    // PART 7: RANGE + IN
    // =========================
    println("\n=== RANGE ===")

    for (num in 1..5) {
        print("$num ")   // 1 2 3 4 5
    }
    println()

    println("Is 3 in 1..5? → ${3 in 1..5}")


    // =========================
    // PART 8: PRACTICE
    // =========================
    println("\n=== PRACTICE ===")

    val num1 = 8
    val num2 = 2

    println("Q1: ${num1 + num2}")   // guess first
    println("Q2: ${num1 * num2}")   // guess first
    println("Q3: ${num1 > num2}")   // true/false?

    var z = 10
    z = z + 5
    println("Q4: $z")   // ?

    var k = 1
    k++
    k++
    println("Q5: $k")   // ?


    // =========================
    // FINAL CHALLENGE
    // =========================
    // Try this yourself:
    // 1. Create 2 numbers
    // 2. Print:
    //    - sum
    //    - difference
    //    - which is bigger
}

