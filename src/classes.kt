fun main() {

    // ================================
    // 1. BASIC CLASS WITH ATTRIBUTES
    // ================================

    class Student {

        // ATTRIBUTES (properties)
        var name: String = "Ken"
        var age: Int = 18
        var grade: String = "B"
    }

    // Creating object
    val student1 = Student()

    // Accessing attributes
    println("Student Name: ${student1.name}")
    println("Age: ${student1.age}")
    println("Grade: ${student1.grade}")


    // ================================
    // 2. CLASS WITH CUSTOM ATTRIBUTES (CONSTRUCTOR)
    // ================================

    class Car(val brand: String, var speed: Int) {
        // attributes are inside constructor

        fun showInfo() {
            println("Brand: $brand | Speed: $speed km/h")
        }
    }

    val car1 = Car("Toyota", 120)
    val car2 = Car("BMW", 180)

    car1.showInfo()
    car2.showInfo()


    // ================================
    // 3. CLASS WITH MULTIPLE ATTRIBUTES + UPDATE
    // ================================

    class Phone(val brand: String, var battery: Int, var storage: Int) {

        fun usePhone() {
            battery -= 10
            println("$brand used. Battery now: $battery%")
        }

        fun installApp(size: Int) {
            if (size <= storage) {
                storage -= size
                println("App installed. Remaining storage: $storage GB")
            } else {
                println("Not enough storage ❌")
            }
        }

        fun status() {
            println("Brand: $brand | Battery: $battery% | Storage: $storage GB")
        }
    }

    val phone1 = Phone("Samsung", 80, 64)

    phone1.status()
    phone1.usePhone()
    phone1.installApp(10)
    phone1.status()


    // ================================
    // 4. REAL-LIFE CLASS: BANK ACCOUNT
    // ================================

    class BankAccount(val owner: String, var balance: Int) {

        fun deposit(amount: Int) {
            balance += amount
            println("$owner deposited $amount. Balance: $balance")
        }

        fun withdraw(amount: Int) {
            if (amount <= balance) {
                balance -= amount
                println("$owner withdrew $amount. Balance: $balance")
            } else {
                println("Insufficient balance ❌")
            }
        }
    }

    val account = BankAccount("Ken", 1000)

    account.deposit(500)
    account.withdraw(300)
}