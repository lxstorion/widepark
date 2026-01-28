package objects

class Car(
    make: String,
    model: String,
    year: Int,
    val numberOfDoors: Int,
    val fuelType: String,
) : Vehicle(make, model, year) {

    override fun start() = println("Car $model started!")

    override fun stop() = println("Car $model stopped!")

    override fun displayInfo() = println("Car[model=$model, make=$make, year=$year, " +
            "numberOfDoors=$numberOfDoors, fuelType=$fuelType]")

}