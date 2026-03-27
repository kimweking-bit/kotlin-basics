fun main() {

    println("=== GREETING FUNCTIONS ===")

    // Simple greeting
    greet()

    // Greeting with a name
    greetPerson("Ken")

    // Greeting with time of day
    goodMorning("Alex")
    goodMorning("Mary")


    println("\n=== MESSAGE FUNCTIONS ===")

    // Simple message function
    showMessage("Welcome to Kotlin!")

    // Different messages
    showMessage("You are learning fast 🚀")


    println("\n=== CALCULATION FUNCTION ===")

    // Adding numbers using function
    val sum = addNumbers(10, 5)
    println("10 + 5 = $sum")


    println("\n=== CHECK FUNCTIONS ===")

    // Check age function
    checkAge(17)
    checkAge(20)


    println("\n=== END ===")
}


// 1. Simple greeting (no input, no return)
fun greet() {
    println("Hello 👋 Welcome!")
}


// 2. Greeting with name (input only)
fun greetPerson(name: String) {
    println("Hello $name 👋 Nice to see you!")
}


// 3. Greeting based on time
fun goodMorning(name: String) {
    println("Good morning $name ☀️")
}


// 4. Show message function
fun showMessage(message: String) {
    println("Message: $message")
}


// 5. Add numbers (input + output)
fun addNumbers(a: Int, b: Int): Int {
    return a + b
}


// 6. Check age function
fun checkAge(age: Int) {

    if (age >= 18) {
        println("Age $age: You are an adult ✅")
    } else {
        println("Age $age: You are still a minor ❌")
    }
}