package local.table

import org.jetbrains.exposed.v1.core.Table

object ReadingsTable : Table("readings") {
    val id = integer("id").autoIncrement()
    val type = varchar("type", 50)
    val value = double("value")
    val date = varchar("date", 20)
    val note = varchar("note", 255).default("")

    override val primaryKey = PrimaryKey(id)
}