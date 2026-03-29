package usecase

import model.ConsumptionResult
import model.MeterType
import repository.ReadingRepository


class GetConsumptionUseCase(private val repository: ReadingRepository) {
    operator fun invoke(type: MeterType): List<ConsumptionResult> {
        val readings = repository.getByType(type).sortedBy { it.date }
        if (readings.size < 2) return emptyList()
        return readings.zipWithNext { a, b ->
            ConsumptionResult(
                fromDate = a.date,
                toDate = a.date,
                consumption = b.value - a.value
            )
        }
    }
}