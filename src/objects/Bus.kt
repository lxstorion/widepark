package objects

class Bus(
    make: String,
    model: String,
    year: Int,
    val capacity: Int,
) : Vehicle(make, model, year) {

    var routeNumber: Int = 0
        set(value) {
            if (value > 0) field = value
        }
        get() = field


    override fun start() = println("Bus with capacity $capacity with route number $routeNumber started!")

    override fun stop() = println("Bus with route number $routeNumber arrived")

    override fun displayInfo() = println("Автобус(модель -> $model, вместимость -> $capacity человек, " +
            "${if (routeNumber == 0) "маршрут не назначен" else "маршрут №$routeNumber"})")

}