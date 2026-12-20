class Employee(
    val lastName: String,
    val firstName: String,
    val patronymic: String,
    val position: String,
    val email: String,
    val phone: String,
    val salary: Int?,        // null = no salary yet
    val age: Int
) {
    // Secondary constructor: for employees on probation (no salary)
    constructor(
        lastName: String,
        firstName: String,
        patronymic: String,
        position: String,
        email: String,
        phone: String,
        age: Int
    ) : this(lastName, firstName, patronymic, position, email, phone, null, age)

    fun printInfo() {
        println("ФИО: $lastName $firstName $patronymic")
        println("Должность: $position")
        println("Email: $email")
        println("Телефон: $phone")
        println("Зарплата: ${if (salary != null) "$salary руб." else "испытательный срок"}")
        println("Возраст: $age лет")
        println()
    }
}

fun main() {
    val employees = arrayOf(
        Employee("Петров", "Алексей", "Иванович", "Менеджер",
            "petrov@example.ru", "+7 (999) 123-45-67", 60000, 35),
        Employee("Сидорова", "Мария", "Петровна", "Бухгалтер",
            "sidorova@example.ru", "+7 (999) 222-33-44", 55000, 42),
        Employee("Кузнецов", "Дмитрий", "Сергеевич", "Разработчик",
            "kuznetsov@example.ru", "+7 (999) 555-66-77", 120000, 28),
        Employee("Орлова", "Елена", "Викторовна", "Директор",
            "orlova@example.ru", "+7 (999) 888-99-00", 200000, 51),
        // Probation, created with the secondary constructor (no salary)
        Employee("Волков", "Иван", "Андреевич", "Стажёр",
            "volkov@example.ru", "+7 (999) 111-22-33", 45)
    )

    println("Сотрудники старше 40 лет:\n")
    employees.forEach { employee ->
        if (employee.age > 40) {
            employee.printInfo()
        }
    }
}