# Utility Tracker

Консольное приложение на Kotlin для отслеживания показаний счётчиков воды, газа, электричества и интернета.

## Стек

- **Kotlin Multiplatform** — архитектура под Desktop, Android, Web
- **Clean Architecture** — domain / data / app разделены по модулям
- **Exposed** — ORM для работы с базой данных
- **SQLite** — локальное хранение данных
- **Koin** — dependency injection
- **kotlinx-datetime** — работа с датами

## Структура проекта
```
utility-tracker/
├── core/
│   ├── domain/          # модели, UseCase, интерфейс репозитория
│   ├── data/            # реализация репозитория (SQLite)
│   └── common/          # утилиты
└── app-console/         # консольное приложение
```

## Возможности

- Добавление показаний счётчиков (вода, газ, электричество, интернет)
- Просмотр всех показаний
- Фильтрация по типу счётчика
- Расчёт расхода между показаниями
- Редактирование и удаление показаний
- Умный ввод даты (сегодня, вчера, позавчера)
- Заметки к показаниям

## Запуск
```bash
./gradlew :app-console:run
```

## Тесты
```bash
# Unit тесты UseCase
./gradlew :core:domain:jvmTest

# Интеграционные тесты SQLite
./gradlew :core:data:jvmTest
```

## Планы

- [ ] PostgreSQL поддержка
- [ ] Android приложение
- [ ] Web интерфейс
- [ ] Compose Multiplatform UI