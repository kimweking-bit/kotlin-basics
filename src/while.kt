fun main() {

    println("=== 1. COUNT 1 TO 5 ===")

    // Prints numbers from 1 to 5
    for (i in 1..5) {
        println(i)
    }


    println("\n=== 2. COUNT BACKWARDS ===")

    // Prints from 5 down to 1
    for (i in 5 downTo 1) {
        println(i)
    }


    println("\n=== 3. EVEN NUMBERS ===")

    // Prints even numbers between 1 and 10
    for (i in 1..10) {
        if (i % 2 == 0) { // if divisible by 2
            println(i)
        }
    }


    println("\n=== 4. SIMPLE WHILE LOOP ===")

    var i = 1

    // Runs while i is less than or equal to 3
    while (i <= 3) {
        println("Hello $i")
        i++ // increase i
    }


    println("\n=== 5. ASK UNTIL CORRECT ===")

    var number = 0

    // Keep asking until user enters 5
    while (number != 5) {
        println("Enter number 5:")
        number = readln().toIntOrNull() ?: 0
    }

    println("Correct!")


    println("\n=== 6. DO-WHILE (RUNS ONCE FIRST) ===")

    var num: Int

    do {
        println("Enter number greater than 2:")
        num = readln().toIntOrNull() ?: 0
    } while (num <= 2)

    println("Nice!")


    println("\n=== 7. SIMPLE MENU ===")

    var choice: Int

    do {
        println("1. Hi")
        println("2. Exit")

        choice = readln().toIntOrNull() ?: 0

        if (choice == 1) {
            println("Hi 👋")
        }

    } while (choice != 2)

    println("Bye 👋")


    println("\n=== END ===")
}