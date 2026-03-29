package usecase

import io.mockk.mockk
import io.mockk.verify
import repository.ReadingRepository
import kotlin.test.Test

class DeleteReadingUseCaseTest {

    private val repository = mockk<ReadingRepository>(relaxed = true)
    private val useCase = DeleteReadingUseCase(repository)

    @Test
    fun `delete calls repository with correct id`() {
        useCase(42)
        verify { repository.delete(42) }
    }
}