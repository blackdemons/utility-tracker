import console.ConsoleHandler
import di.appModule
import org.koin.core.context.GlobalContext.startKoin
import java.io.PrintStream

fun main() {
    System.setOut(PrintStream(System.out, true, "UTF-8"))

    startKoin {modules(appModule)}

    val handler = org.koin.java.KoinJavaComponent.getKoin().get<ConsoleHandler>()

    while (true) {
        println("\n=== Учет показаний ===")
        println("1. Добавление показание")
        println("2. Все показания")
        println("3. По типу счётчика")
        println("4. Расход за период")
        println("5. Редактирование показание")
        println("6. Удалить показание")
        println("0. Выход")
        print("Выберите пункт:")

        when (readlnOrNull()) {
            "1" -> handler.handleAdd()
            "2" -> handler.handleShowAll()
            "3" -> handler.handleShowByType()
            "4" -> handler.handleConsumption()
            "5" -> handler.handleEdit()
            "6" -> handler.handleDelete()
            "0" -> { println("Пока!"); return }
            else -> println("Неверный пункт, попробуйте снова")
        }
    }
}




