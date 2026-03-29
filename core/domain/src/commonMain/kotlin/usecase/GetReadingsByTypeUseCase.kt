package usecase

import model.MeterType
import model.Reading
import repository.ReadingRepository

class GetReadingsByTypeUseCase(private val repository: ReadingRepository) {
    operator fun invoke(type: MeterType): List<Reading> = repository.getByType(type)
}