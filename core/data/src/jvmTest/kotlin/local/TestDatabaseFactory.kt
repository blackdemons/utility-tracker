package local

import local.table.ReadingsTable
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import java.io.File

object TestDatabaseFactory {
    private var initialized = false

    fun init() {
        if (!initialized) {
            val testDbFile = File("build/test-utility.db")
            Database.connect(
                url = "jdbc:sqlite:${testDbFile.absolutePath}",
                driver = "org.sqlite.JDBC"
            )
            initialized = true
        }
        transaction {
            SchemaUtils.drop(ReadingsTable)
            SchemaUtils.create(ReadingsTable)
        }
    }
}