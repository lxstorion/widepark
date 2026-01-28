package objects

import objects.enums.BicycleType

class Bicycle(
    make: String,
    model: String,
    year: Int,
    val type: BicycleType,
    val hasBell: Boolean,
) : Vehicle(make, model, year) {

    override fun start() = println("${type.name} bicycle $model started!")

    override fun stop() = println("${type.name} bicycle $model stopped!")

    override fun displayInfo() = println("Bicycle[model=$model, make=$make, year=$year, type=${type.name}, " +
            "hasBell=${if (hasBell) "yes" else "no"}]")

}