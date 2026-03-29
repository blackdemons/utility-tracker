package local

import local.table.ReadingsTable
import model.MeterType
import model.Reading
import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.jdbc.update
import repository.ReadingRepository

class SqliteReadingRepository : ReadingRepository {

    override fun add(reading: Reading): Unit = transaction {
        ReadingsTable.insert {
            it[type] = reading.type.name
            it[value] = reading.value
            it[date] = reading.date
            it[note] = reading.note
        }
    }

    override fun getAll(): List<Reading> = transaction {
        ReadingsTable.selectAll()
            .orderBy(ReadingsTable.date)
            .map { it.toReading() }
    }

    override fun getByType(type: MeterType): List<Reading> = transaction {
        ReadingsTable.selectAll()
            .where { ReadingsTable.type eq type.name }
            .orderBy(ReadingsTable.date)
            .map { it.toReading() }
    }

    override fun getById(id: Int): Reading? = transaction {
        ReadingsTable.selectAll()
            .where { ReadingsTable.id eq id }
            .map { it.toReading() }
            .firstOrNull()
    }

    override fun update(reading: Reading): Unit = transaction {
        ReadingsTable.update({ ReadingsTable.id eq reading.id }) {
            it[value] = reading.value
            it[note] = reading.note
        }
    }

    override fun delete(id: Int): Unit = transaction {
        ReadingsTable.deleteWhere { ReadingsTable.id eq id }
    }

    private fun ResultRow.toReading() = Reading(
        id = this[ReadingsTable.id],
        type = MeterType.valueOf(this[ReadingsTable.type]),
        value = this[ReadingsTable.value],
        date = this[ReadingsTable.date],
        note = this[ReadingsTable.note]
    )
}