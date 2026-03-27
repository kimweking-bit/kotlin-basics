fun main() {

    println("=== BASIC FOR LOOPS ===")

    // 1. Count from 1 to 5
    for (i in 1..5) {
        println(i)
    }


    println("\n=== BACKWARDS COUNT ===")

    // 2. Count from 5 to 1
    for (i in 5 downTo 1) {
        println(i)
    }


    println("\n=== STEP SKIPPING ===")

    // 3. Skip numbers (1,3,5,7,9)
    for (i in 1..10 step 2) {
        println(i)
    }


    println("\n=== EVEN NUMBERS ===")

    // 4. Print only even numbers
    for (i in 1..10) {
        if (i % 2 == 0) {
            println(i)
        }
    }


    println("\n=== MULTIPLICATION TABLE ===")

    // 5. Multiplication table of 2
    for (i in 1..10) {
        println("2 x $i = ${2 * i}")
    }


    println("\n=== STAR PATTERNS ===")

    // 6. Increasing stars
    // *
    // * *
    // * * *
    for (i in 1..5) {
        for (j in 1..i) {
            print("* ")
        }
        println()
    }


    println("\n---")

    // 7. Decreasing stars
    // * * * * *
    // * * * *
    // * * *
    // * *
    // *
    for (i in 5 downTo 1) {
        for (j in 1..i) {
            print("* ")
        }
        println()
    }


    println("\n---")

    // 8. Right-aligned triangle
    for (i in 1..5) {

        for (space in 1..(5 - i)) {
            print(" ")
        }

        for (star in 1..i) {
            print("* ")
        }

        println()
    }


    println("\n=== NUMBER PYRAMID ===")

    // 9. Number pyramid
    //     1
    //    2 2
    //   3 3 3
    //  4 4 4 4
    // 5 5 5 5 5

    for (i in 1..5) {

        // spaces before numbers
        for (space in 1..(5 - i)) {
            print(" ")
        }

        // print numbers instead of stars
        for (j in 1..i) {
            print("$i ")
        }

        println()
    }


    println("\n=== DIAMOND PATTERN ===")

    // 10. Diamond pattern
    //     *
    //    * *
    //   * * *
    //  * * * *
    // * * * * *
    //  * * * *
    //   * * *
    //    * *
    //     *

    val n = 5

    // Top half of diamond
    for (i in 1..n) {

        for (space in 1..(n - i)) {
            print(" ")
        }

        for (star in 1..i) {
            print("* ")
        }

        println()
    }

    // Bottom half of diamond
    for (i in (n - 1) downTo 1) {

        for (space in 1..(n - i)) {
            print(" ")
        }

        for (star in 1..i) {
            print("* ")
        }

        println()
    }


    println("\n=== END ===")
}