package usecase

import io.mockk.every
import io.mockk.mockk
import model.MeterType
import model.Reading
import repository.ReadingRepository
import kotlin.test.Test
import kotlin.test.assertEquals

class GetConsumptionUseCaseTest {

    private val repository = mockk<ReadingRepository>()
    private val useCase = GetConsumptionUseCase(repository)

    @Test
    fun `calculates consumption between readings`() {
        every { repository.getByType(MeterType.WATER) } returns listOf(
            Reading(1, MeterType.WATER, 100.0, "2024-01-01"),
            Reading(2, MeterType.WATER, 150.0, "2024-02-01"),
            Reading(3, MeterType.WATER, 200.0, "2024-03-01")
        )

        val result = useCase(MeterType.WATER)

        assertEquals(2, result.size)
        assertEquals(50.0, result[0].consumption)
        assertEquals(50.0, result[1].consumption)
    }

    @Test
    fun `returns empty when less than 2 readings`() {
        every { repository.getByType(MeterType.WATER) } returns listOf(
            Reading(1, MeterType.WATER, 100.0, "2024-01-01")
        )
        val result = useCase(MeterType.WATER)
        assertEquals(0, result.size)
    }

    @Test
    fun `returns empty when no readings`() {
        every { repository.getByType(MeterType.WATER) } returns emptyList()
        val result = useCase(MeterType.WATER)
        assertEquals(0, result.size)
    }
}