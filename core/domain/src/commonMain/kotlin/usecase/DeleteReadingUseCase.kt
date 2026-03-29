package usecase

import repository.ReadingRepository

class DeleteReadingUseCase(private val repository: ReadingRepository) {
    operator fun invoke(id: Int) = repository.delete(id)
}