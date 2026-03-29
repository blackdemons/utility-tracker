package usecase

import model.Reading
import repository.ReadingRepository

class GetReadingsUseCase(private val repository: ReadingRepository) {
    operator fun invoke(): List<Reading> = repository.getAll()
}