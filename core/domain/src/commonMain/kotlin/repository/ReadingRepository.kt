package repository

import model.MeterType
import model.Reading

interface ReadingRepository {
    fun add(reading: Reading)
    fun getAll(): List<Reading>
    fun getByType(type: MeterType): List<Reading>
    fun getById(id: Int): Reading?
    fun update(reading: Reading)
    fun delete(id: Int)
}