package objects

open class Vehicle(val make: String, val model: String, val year: Int) {

    var isOnService: Boolean = false
        set(value) {
            field = value
        }
        get() = field

    open fun start() = println("Vehicle $model started")

    open fun stop() = println("Vehicle $model stopped")

    open fun displayInfo() = println("Vehicle $model of $make, $year of equipment")

}