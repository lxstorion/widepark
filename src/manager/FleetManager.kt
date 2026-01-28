package manager

import objects.Bus
import objects.Vehicle

class FleetManager {

    companion object {
        const val CAPACITY = 100
    }

    private val park: MutableList<Vehicle> = mutableListOf()

    fun registerVehicle(vehicle: Vehicle) {

        park.add(vehicle)
        println("Новое транспортное средство успешно добавлено в регистр парка")
        print("Информация о добавленном транспортном средстве: ")
        vehicle.displayInfo()

    }

    fun isVehicleExists(vehicle: Vehicle): Boolean {
        return park.contains(vehicle)
    }

    fun isParkFull(): Boolean {
        return park.size == CAPACITY
    }

    fun getParkContent(): List<Vehicle> {
        return park.toList()
    }

    fun serviceVehicle(vehicle: Vehicle) {
        vehicle.isOnService = true
    }

    fun setVehicleRoute(vehicle: Vehicle, routeNumber: Int) {
        val bus = vehicle as? Bus ?: return
        bus.routeNumber = routeNumber
    }

}