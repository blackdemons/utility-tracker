package usecase

import io.mockk.mockk
import io.mockk.verify
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import model.MeterType
import model.Reading
import org.junit.Test
import repository.ReadingRepository
import java.time.ZonedDateTime

class AddReadingUseCaseTest {
    private val repository  = mockk<ReadingRepository>(relaxed = true)
    private val useCase = AddReadingUseCase(repository)

    @Test
    fun `add reading calls repository`() {
        val reading = Reading(
            id = 1,
            type = MeterType.WATER,
            value = 100.0,
            date = Clock.System.todayIn(TimeZone.currentSystemDefault()).toString()
        )
        useCase.invoke(reading)
        verify { repository.add(reading) }
    }
}