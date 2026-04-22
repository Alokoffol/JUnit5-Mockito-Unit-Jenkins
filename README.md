# JUnit5-Mockito-Unit-Jenkins

## Описание

Учебный проект для демонстрации **модульного тестирования** с использованием **JUnit 5** и **Mockito**.

Проект включает тестирование:
- Калькулятора (простые арифметические операции)
- Сервиса пользователей (с моками репозитория)
- Утилитных методов для работы со строками

## Технологии

- Java 17
- JUnit 5
- Mockito
- Maven
- Jenkins

## Запуск тестов локально

```bash
mvn clean test

## Запуск тестов локально

Создать Pipeline-задачу

Указать репозиторий:
https://github.com/Alokoffol/JUnit5-Mockito-Unit-Jenkins

Script Path: Jenkinsfile

Запустить сборку
    

## Структура проекта

```text
src/test/java/
├── service/
│   ├── CalculatorService.java
│   ├── User.java
│   ├── UserRepository.java
│   └── UserService.java
├── tests/
│   ├── StringUtilsTest.java
│   ├── CalculatorServiceTest.java
│   └── UserServiceTest.java
└── util/
    └── StringUtils.java