package console

import kotlinx.datetime.*
import model.MeterType
import model.Reading
import usecase.*

class ConsoleHandler (
    private val addReading: AddReadingUseCase,
    private val getReadings: GetReadingsUseCase,
    private val getByType: GetReadingsByTypeUseCase,
    private val getConsumption: GetConsumptionUseCase,
    private val editReading: EditReadingUseCase,
    private val deleteReading: DeleteReadingUseCase
){
    fun handleAdd() {
        val type = selectType() ?: return

        print("Показание: ")
        val value = readlnOrNull()?.toDoubleOrNull() ?: run { println("Неверное число"); return }

        val date = inputDate()

        print("Заметка (Enter = пропустить): ")
        val note = readlnOrNull()?.trim() ?:""

        val id = (getReadings().maxOfOrNull { it.id } ?: 0) + 1
        addReading(Reading(id, type, value, date.toString(), note))
        println("✓ Сохранено: ${type.displayName} — $value — $date")
    }

    fun handleShowAll() {
        val readings = getReadings()
        if (readings.isEmpty()) { println("Нет показаний"); return }
        println("\n--- Все показания ---")
        readings.forEach { printReading(it) }
    }

    fun handleShowByType() {
        val type = selectType() ?: return
        val readings = getByType(type)
        if (readings.isEmpty()) { println("Нет показаний для ${type.displayName}"); return }
        println("\n--- ${type.displayName} ---")
        readings.forEach { printReading(it) }
    }

    fun handleConsumption() {
        val type = selectType() ?: return
        val results = getConsumption(type)
        if (results.isEmpty()) { println("Нужно минимум 2 показания"); return }
        println("\n--- Расход ${type.displayName} ---")
        results.forEach { println("  ${it.fromDate} → ${it.toDate}: ${"%.2f".format(it.consumption)}") }
    }

    fun handleEdit() {
        val readings = getReadings()
        if (readings.isEmpty()) { println("Нет показаний"); return }
        readings.forEach { printReading(it) }

        print("\nID для редактирования: ")
        val id = readlnOrNull()?.toIntOrNull() ?: return
        val old = readings.firstOrNull { it.id == id } ?: run { println("Не найдено"); return }

        println("Текущее: ${old.type.displayName} | ${old.value} | ${old.date} | \"${old.note}\"")

        print("Новое значение (Enter = ${old.value}): ")
        val value = readlnOrNull()?.toDoubleOrNull() ?: old.value

        print("Новая заметка (Enter = оставить): ")
        val note = readlnOrNull()?.takeIf { it.isNotBlank() } ?: old.note

        editReading(old.copy(value = value, note = note))
        println("✓ Обновлено")
    }

    fun handleDelete() {
        val readings = getReadings()
        if (readings.isEmpty()) { println("Нет показаний"); return }
        readings.forEach { printReading(it) }

        print("\nID для удаления: ")
        val id = readlnOrNull()?.toIntOrNull() ?: return
        deleteReading(id)
        println("✓ Удалено")
    }



    // ─── Вспомогательные ─────────────────────────────────────────
    fun selectType(): MeterType? {
        println("\n Тип счетчика:")
        MeterType.entries.forEachIndexed { index, type -> println("${index + 1}. ${type.displayName}") }
        print("Ввудите номер или название: ")
        val input = readlnOrNull() ?: return null
        val byIndex = input.toIntOrNull()?.minus(1)?.let { MeterType.entries.getOrNull(it) }
        return byIndex ?: MeterType.fromInput(input) ?: run { println("Неверный тип"); null }
    }

    fun inputDate(): LocalDate {
        print("Дата (Enter = сегодня, 'вчера', 'позавчера', или 2024-01-01): ")
        val input = readlnOrNull()?.trim() ?: ""
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        return when (input.lowercase()) {
            "", "сегодня" -> today
            "вчера" -> today.minus(1, DateTimeUnit.DAY)
            "позавчера" -> today.minus(2, DateTimeUnit.DAY)
            else -> runCatching { LocalDate.parse(input) }.getOrElse {
                println("Неверный формат, ставлю сегодня")
                today
            }
        }

    }

    fun printReading(readings: Reading){
        val note = if (readings.note.isNotEmpty()) " | \"${readings.note}\"" else ""
        println(" ${readings.id}. [${readings.type.displayName}] ${readings.value} — ${readings.date}$note")
    }
}