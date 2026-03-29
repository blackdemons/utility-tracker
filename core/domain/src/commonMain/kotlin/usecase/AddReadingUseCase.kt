package usecase

import model.Reading
import repository.ReadingRepository

class AddReadingUseCase(private val repository: ReadingRepository) {
    operator fun invoke(reading: Reading) = repository.add(reading)
}