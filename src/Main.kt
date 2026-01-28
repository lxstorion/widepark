import manager.FleetManager
import objects.Bicycle
import objects.Bus
import objects.Car
import objects.Vehicle
import objects.enums.BicycleType

val fleetManager: FleetManager = FleetManager()

fun main() {

    println("Вас приветствует консольное приложение парка транспортных средств WidePark!")

    while (true) {

        println()
        println("********************************* МЕНЮ *************************************")

        println("Вам доступны следующие команды")
        println("1. Зарегистрировать свое ТС\n" +
                "2. Запланировать обслуживание ТС\n" +
                "3. Назначить ТС на маршрут\n" +
                "4. Информация о состоянии парка\n" +
                "5. Выход из программы")
        print("Введите номер желаемого действия: ")
        val input = readlnOrNull()?.toIntOrNull()
        if (input == null || input !in 1..5) {
            println("Такого действия не существует")
            continue
        }

        when (input) {
            1 -> register()
            2 -> serviceVehicle()
            3 -> defineVehicleRoute()
            4 -> parkInfo()
            5 -> return
        }

    }

}

/**
 * Функция регистрации нового транспортного средства
 */
fun register() {

    println()
    println("***************************** Процесс регистрации ************************************")

    if (fleetManager.isParkFull()) {
        println("Ошибка. Парк заполнен. Попробуйте обратиться к процессу регистрации ТС позже")
        return
    }

    fun validateVehicleInfo(vehicleType: Int): Vehicle {

        while (true) {

            print("Введите модель транспортного средства: ")
            val model = readlnOrNull()
            if (model == null || model.isEmpty()) {
                println("Наименование модели ТС не может быть пустым")
                continue
            }
            print("Введите производителя вашего ТС: ")
            val make = readlnOrNull()
            if (make == null || make.isEmpty()) {
                println("Наименование производителя ТС не может быть пустым")
                continue
            }

            print("Введите год комплектации вашего ТС: ")
            val year = readlnOrNull()?.toIntOrNull()
            if (year == null || year !in 1900..2026) {
                println("Невалидный год комплектации")
                continue
            }

            when (vehicleType) {
                1 -> {
                    while (true) {
                        println("У вашего автомобиля...")
                        println("1. 2 двери")
                        println("2. 4 двери")
                        print("Укажите номер подходящего варианта: ")
                        val doors = readlnOrNull()?.toIntOrNull()
                        if (doors == null || doors !in 1..2) {
                            println("Указан невалидный вариант")
                            continue
                        }

                        print("Введите тип топлива вашего автомобиля: ")
                        val fuelType = readlnOrNull()
                        if (fuelType == null) {
                            println("Тип топлива не может быть пустым")
                            continue
                        }

                        return Car(make, model, year, if (doors == 1) 2 else 4, fuelType)
                    }
                }
                2 -> {
                    while (true) {
                        println("Тип вашего велосипеда")
                        println("1. Горный\n2. Шоссейный\n")
                        print("Введите подходящий вариант: ")
                        val type = readlnOrNull()?.toIntOrNull()
                        if (type == null || type !in 1..2) {
                            println("Невалидный тип велосипеда")
                            continue
                        }
                        val bicycleType = if (type == 1) BicycleType.MOUNTAIN else BicycleType.ROAD

                        println("Имеется ли у вашего велосипеда звонок?")
                        println("1. Да\n2. Нет")
                        print("Введите подходящий вариант: ")
                        val input = readlnOrNull()?.toIntOrNull()
                        if (input == null || input !in 1..2) {
                            println("Неверный ввод")
                            continue
                        }
                        val hasBell = input == 1

                        return Bicycle(make, model, year, bicycleType, hasBell)
                    }

                }
                3 -> {
                    while (true) {

                        print("Введите вместимость вашего автобуса: ")
                        val capacity = readlnOrNull()?.toIntOrNull()
                        if (capacity == null || capacity !in 10..200) {
                            println("Невалидное значение вместимости")
                            continue
                        }

                        return Bus(make, model, year, capacity)

                    }
                }
            }

        }

    }

    println()
    println("Процесс регистрации нового транспортного средства")
    println()

    // валидация ввода информации о новом ТС
    while(true) {

        println("Какого типа транспортное средство вы желаете добавить в регистр парка?")
        println()
        println("1. Автомобиль\n2. Велосипед\n3. Автобус\n")
        print("Введите номер: ")

        var input = readlnOrNull()
        val vehicleType = input?.toIntOrNull()
        if (vehicleType == null || vehicleType !in 1..3) {
            println("Неверный тип ТС. Попробуйте снова")
            continue
        }

        val vehicle: Vehicle = validateVehicleInfo(vehicleType)

        if (fleetManager.isVehicleExists(vehicle)) {
            println("Произошла ошибка. Данное ТС уже внесено в регистр парка")
            return
        }
        fleetManager.registerVehicle(vehicle)

        break

    }

}

/**
 * Функция для планирования обслуживания ТС
 */
fun serviceVehicle() {

    println()
    println("******************************** Обслуживание ТС **************************************")

    println("Транспортные средства, находящиеся в регистре парка: ")
    val parkContent = fleetManager.getParkContent().filter { v -> !v.isOnService }

    if (parkContent.isEmpty()) {
        println("Нет транспортных средств")
        return
    }

    parkContent.forEachIndexed { index, vehicle ->
        print("${index+1}. ")
        vehicle.displayInfo()
    }

    println()

    while (true) {
        print("Введите номер транспортного средства, которое необходимо отправить на обслуживание: ")
        val num = readlnOrNull()?.toIntOrNull()
        if (num == null || num !in 1..parkContent.size) {
            println("Неверный номер")
            continue
        }
        val vehicle = parkContent[num - 1]
        fleetManager.serviceVehicle(vehicle)
        println("ТС успешно поставлено на обслуживание!")
        return
    }

}

/**
 * Функция для назначения маршрута для ТС
 */
fun defineVehicleRoute() {

    println()
    println("********************************** Назначение маршрута ****************************************")
    println()

    val buses = fleetManager.getParkContent().filter { v -> v is Bus && !v.isOnService }

    if (buses.isEmpty()) {
        println("Ошибка. На данный момент в парке отстутствуют автобусы. Попробуйте позже")
        return
    }

    while (true) {

        buses.forEachIndexed { index, vehicle ->
            print("${index + 1}. ")
            vehicle.displayInfo()
        }
        println()

        print("Введите номер автобуса, у которого желаете задать новый маршрут: ")
        val num = readlnOrNull()?.toIntOrNull()
        if (num == null || num !in 1..buses.size) {
            println("Неверный номер")
            continue
        }

        val bus = buses[num - 1]

        print("Введите номер маршрута: ")
        val routeNumber = readlnOrNull()?.toIntOrNull()
        if (routeNumber == null || routeNumber <= 0) {
            println("Неверный номер маршрута. Он не может равняться 0 или быть отрицательным")
            continue
        }

        fleetManager.setVehicleRoute(bus, routeNumber)
        println()
        println("Маршрут успешно изменен")

        return

    }

}

/**
 * Функция для отображения состояния парка
 */
fun parkInfo() {

    println()
    println("******************************* Состояние парка ***********************************")

    val parkContent = fleetManager.getParkContent()

    println()

    println("Общая вместимость парка: ${FleetManager.CAPACITY}")
    println("------------------------------------------------------------------------------------")
    println("Общее количество автомобилей: ${parkContent.filter { v -> v is Car }.size}")
    println("Общее количество велосипедов: ${parkContent.filter { v -> v is Bicycle }.size}")
    println("Общее количество автобусов: ${parkContent.filter { v -> v is Bus }.size}")
    println("------------------------------------------------------------------------------------")
    println("Общее количество ТС, находящихся на обслуживании: ${parkContent.filter { v -> v.isOnService }.size}")
    println("------------------------------------------------------------------------------------")
    println("Мест под ТС осталось: ${FleetManager.CAPACITY - parkContent.size}")

    println()


}