# JUnit5-Mockito-Unit-Jenkins

## 📖 Описание

Учебный проект для демонстрации **модульного тестирования** с использованием **JUnit 5** и **Mockito**.

Проект включает тестирование:
- ✅ **Калькулятора**: арифметические операции
- ✅ **Сервиса пользователей**: использование Mockito, мокирование репозитория
- ✅ **Утилитных методов**: работа со строками

## 🛠 Технологии

| Технология | Назначение |
|------------|------------|
| Java 17    | Язык программирования |
| JUnit 5    | Фреймворк для модульного тестирования |
| Mockito    | Библиотека для создания мок-объектов |
| Maven      | Система сборки проекта |
| Jenkins    | Инструмент непрерывной интеграции (CI/CD) |

## 🚀 Запуск тестов локально

Для запуска всех тестов и сборки проекта выполните команду в корне директории:

```bash
mvn clean test

## Запуск через Jenkins

    Создать Pipeline-задачу

    Указать репозиторий: https://github.com/Alokoffol/JUnit5-Mockito-Unit-Jenkins

    Script Path: Jenkinsfile

    Запустить сборку

---

## Структура проекта

```text
src/test/java/
├── service/
│   ├── CalculatorService.java
│   ├── CalculatorServiceTest.java
│   ├── User.java
│   ├── UserRepository.java
│   └── UserService.java
├── tests/
│   ├── StringUtilsTest.java
│   └── UserServiceTest.java
└── util/
    ├── StringUtils.java
    └── StringUtilsTest.java