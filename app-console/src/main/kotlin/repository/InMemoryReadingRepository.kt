package repository

import model.MeterType
import model.Reading

class InMemoryReadingRepository: ReadingRepository {
    private val readings = mutableListOf<Reading>()
    override fun add(reading: Reading) {
        readings.add(reading)
    }

    override fun getAll(): List<Reading> = readings.toList()

    override fun getByType(type: MeterType): List<Reading> =
        readings.filter { it.type == type }

    override fun getById(id: Int): Reading? =
        readings.firstOrNull { it.id == id }

    override fun update(reading: Reading) {
        val index = readings.indexOfFirst { it.id == reading.id }
        if (index != -1) readings[index] = reading
    }

    override fun delete(id: Int) {
        readings.removeIf { it.id == id }
    }
}