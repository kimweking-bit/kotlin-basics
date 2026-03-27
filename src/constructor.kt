// ===============================
// KOTLIN CONSTRUCTORS - FULL GUIDE
// ===============================

// A class represents a "blueprint" for objects
class Student(var name: String, var age: Int, var grade: String) {

    // INIT BLOCK:
    // Runs automatically when an object is created
    init {
        println("A new student has been created: $name")
    }

    // SECONDARY CONSTRUCTOR:
    // This allows creating a student WITHOUT giving a grade
    constructor(name: String, age: Int) : this(name, age, "Not Assigned") {
        println("Secondary constructor used (no grade provided)")
    }

    // FUNCTION inside the class
    fun introduce() {
        println("Hello, my name is $name")
        println("I am $age years old")
        println("My grade is $grade")
        println("----------------------------")
    }
}

// MAIN FUNCTION - program starts here
fun main() {

    // ===============================
    // EXAMPLE 1: Using PRIMARY CONSTRUCTOR
    // ===============================
    // We provide ALL values (name, age, grade)
    val student1 = Student("Ken", 18, "A")

    // Output:
    // A new student has been created: Ken

    student1.introduce()

    // ===============================
    // EXAMPLE 2: Using SECONDARY CONSTRUCTOR
    // ===============================
    // We DO NOT provide grade → default is used
    val student2 = Student("Brian", 17)

    // Output:
    // A new student has been created: Brian
    // Secondary constructor used (no grade provided)

    student2.introduce()

    // ===============================
    // EXAMPLE 3: Creating MULTIPLE students
    // ===============================
    val student3 = Student("Alice", 19, "B")
    val student4 = Student("John", 16)

    student3.introduce()
    student4.introduce()

    // ===============================
    // KEY LEARNING POINTS:
    // ===============================
    // 1. Constructor runs when object is created
    // 2. Primary constructor = main way to create objects
    // 3. Secondary constructor = extra options
    // 4. init block runs automatically
    // 5. "this(...)" connects to the primary constructor
}