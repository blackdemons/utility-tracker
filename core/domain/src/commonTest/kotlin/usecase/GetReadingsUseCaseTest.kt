package usecase

import io.mockk.every
import io.mockk.mockk
import model.MeterType
import model.Reading
import repository.ReadingRepository
import kotlin.test.Test
import kotlin.test.assertEquals

class GetReadingsUseCaseTest {

    private val repository = mockk<ReadingRepository>()
    private val useCase = GetReadingsUseCase(repository)

    @Test
    fun `returns all readings from repository`() {
        val readings = listOf(
            Reading(1, MeterType.WATER, 100.0, "2024-01-01"),
            Reading(2, MeterType.GAS, 50.0, "2024-01-02")
        )
        every { repository.getAll() } returns readings

        val result = useCase()

        assertEquals(2, result.size)
        assertEquals(MeterType.WATER, result[0].type)
    }

    @Test
    fun `returns empty list when no readings`() {
        every { repository.getAll() } returns emptyList()
        val result = useCase()
        assertEquals(0, result.size)
    }
}