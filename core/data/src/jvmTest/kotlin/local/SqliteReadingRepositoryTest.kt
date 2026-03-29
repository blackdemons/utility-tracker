package local

import model.MeterType
import model.Reading
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class SqliteReadingRepositoryTest {

    private lateinit var repository: SqliteReadingRepository

    @BeforeTest
    fun setup() {
        TestDatabaseFactory.init()
        repository = SqliteReadingRepository()
    }

    @Test
    fun `add and getAll returns saved reading`() {
        val reading = Reading(0, MeterType.WATER, 100.0, "2024-01-01", "тест")
        repository.add(reading)

        val result = repository.getAll()

        assertEquals(1, result.size)
        assertEquals(MeterType.WATER, result[0].type)
        assertEquals(100.0, result[0].value)
        assertEquals("тест", result[0].note)
    }

    @Test
    fun `getAll returns empty when no readings`() {
        val result = repository.getAll()
        assertEquals(0, result.size)
    }

    @Test
    fun `getByType returns only matching type`() {
        repository.add(Reading(0, MeterType.WATER, 100.0, "2024-01-01"))
        repository.add(Reading(0, MeterType.GAS, 50.0, "2024-01-02"))
        repository.add(Reading(0, MeterType.WATER, 120.0, "2024-01-03"))

        val result = repository.getByType(MeterType.WATER)

        assertEquals(2, result.size)
        result.forEach { assertEquals(MeterType.WATER, it.type) }
    }

    @Test
    fun `getById returns correct reading`() {
        repository.add(Reading(0, MeterType.GAS, 75.0, "2024-01-01"))
        val id = repository.getAll().first().id

        val result = repository.getById(id)

        assertNotNull(result)
        assertEquals(MeterType.GAS, result.type)
        assertEquals(75.0, result.value)
    }

    @Test
    fun `getById returns null for unknown id`() {
        val result = repository.getById(999)
        assertNull(result)
    }

    @Test
    fun `update changes value and note`() {
        repository.add(Reading(0, MeterType.ELECTRICITY, 200.0, "2024-01-01", "старая"))
        val saved = repository.getAll().first()

        repository.update(saved.copy(value = 250.0, note = "новая"))

        val updated = repository.getById(saved.id)
        assertNotNull(updated)
        assertEquals(250.0, updated.value)
        assertEquals("новая", updated.note)
    }

    @Test
    fun `delete removes reading`() {
        repository.add(Reading(0, MeterType.WATER, 100.0, "2024-01-01"))
        val id = repository.getAll().first().id

        repository.delete(id)

        assertNull(repository.getById(id))
        assertEquals(0, repository.getAll().size)
    }

    @Test
    fun `delete unknown id does nothing`() {
        repository.add(Reading(0, MeterType.WATER, 100.0, "2024-01-01"))
        repository.delete(999)
        assertEquals(1, repository.getAll().size)
    }
}