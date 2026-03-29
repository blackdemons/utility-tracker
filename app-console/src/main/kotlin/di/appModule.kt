package di

import console.ConsoleHandler
import local.DatabaseFactory
import local.SqliteReadingRepository
import org.koin.dsl.module
import repository.InMemoryReadingRepository
import repository.ReadingRepository
import usecase.AddReadingUseCase
import usecase.DeleteReadingUseCase
import usecase.EditReadingUseCase
import usecase.GetConsumptionUseCase
import usecase.GetReadingsByTypeUseCase
import usecase.GetReadingsUseCase


val appModule = module {
    single<ReadingRepository> {
        DatabaseFactory.init()
        SqliteReadingRepository()
    }

    factory { AddReadingUseCase(get()) }
    factory { GetReadingsUseCase(get()) }
    factory { GetReadingsByTypeUseCase(get()) }
    factory { GetConsumptionUseCase(get()) }
    factory { EditReadingUseCase(get()) }
    factory { DeleteReadingUseCase(get()) }

    single { ConsoleHandler(get(), get(), get(), get(), get(), get()) }
}