fun main() {

    // Ask the user to enter a number
    println("Enter a number from 1 to 7:")

    // Read input from the user
    // toIntOrNull() safely converts input to an Int
    // If the user enters something invalid (like text), it returns null
    // ?: 0 means if null, use 0 as a default value
    var num = readln().toIntOrNull() ?: 0

    // 'when' works like switch in other languages
    when (num) {

        1 -> println("Today is Monday")
        2 -> println("Today is Tuesday")
        3 -> println("Today is Wednesday")
        4 -> println("Today is Thursday")
        5 -> println("Today is Friday")
        6 -> println("Today is Saturday")
        7 -> println("Today is Sunday")

        // This runs if none of the above numbers match
        else -> println("Invalid input! Please enter a number between 1 and 7.")
    }
}