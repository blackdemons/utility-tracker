package usecase

import model.Reading
import repository.ReadingRepository

class EditReadingUseCase(private val repository: ReadingRepository) {
    operator fun invoke(reading: Reading) = repository.update(reading)
}