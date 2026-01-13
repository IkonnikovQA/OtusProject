# Wishlist Automation Project

## Архитектура проекта

Проект представляет собой фреймворк автоматизированного тестирования для веб-приложения "Список желаний". Архитектура основана на паттерне Page Object Model (POM) для лучшей организации и поддержки кода тестов.

### Структура проекта

```
src/
├── main/
│   └── java/wishlist/
│       ├── pages/           # Классы Page Object для различных страниц
│       │   ├── CreateGiftModal.java
│       │   ├── CreateWishlistModal.java
│       │   ├── LoginPage.java
│       │   ├── RegistrationPage.java
│       │   ├── WishlistDetailsPage.java
│       │   └── WishlistsPage.java
│       └── utils/           # Утилиты и вспомогательные классы
│           ├── TestDataManager.java
│           └── WebDriverFactory.java
└── test/
    └── java/wishlist/tests/ # Классы тестов
        ├── BaseTest.java
        ├── AuthTest.java
        └── WishlistTest.java
```

### Компоненты

#### Page Objects
Каждая страница приложения представлена отдельным классом, содержащим элементы управления и методы взаимодействия с ними. Все классы находятся в пакете `wishlist.pages`.

#### Утилиты
- `WebDriverFactory.java`: Фабрика для создания экземпляров WebDriver с поддержкой потокобезопасности через ThreadLocal
- `TestDataManager.java`: Управление тестовыми данными и параметрами из внешнего файла конфигурации

#### Тесты
- `BaseTest.java`: Абстрактный базовый класс для всех тестов, содержит общую логику инициализации драйвера
- `AuthTest.java`: Тесты аутентификации пользователя
- `WishlistTest.java`: Тесты функционала списков желаний

## Инструкция по запуску

### Предварительные требования
- Java 11 или выше
- Gradle
- Установленный браузер (Chrome или Firefox)

### Настройка окружения

1. Клонируйте репозиторий:
```bash
git clone <repository-url>
cd OtusProject
```

2. Убедитесь, что файл `testdata.properties` содержит необходимые настройки:
```properties
baseUrl=http://localhost:8080
browser=chrome
username=test_user
password=test_password
email=test@example.com
```

### Запуск тестов

#### Запуск всех тестов:
```bash
./gradlew test
```

#### Запуск конкретного теста:
```bash
./gradlew test --tests "WishlistTest.shouldSuccessfullyCreateNewWishlist"
```

#### Запуск с указанием браузера:
```bash
./gradlew test -Dbrowser=firefox
```

#### Запуск в режиме headless:
```bash
./gradlew test -Dheadless=true
```

### Параметры запуска

- `baseUrl` - URL тестируемого приложения
- `browser` - Браузер для запуска тестов (chrome, firefox)
- `remote` - Использовать удаленный WebDriver (true/false)
- `remote.url` - URL удаленного сервера WebDriver

### Отчеты

После выполнения тестов отчеты генерируются в директории `build/reports/tests/test/`

## Особенности реализации

### Потокобезопасность
Для обеспечения корректной работы при параллельном выполнении тестов используется ThreadLocal в классе WebDriverFactory, что гарантирует уникальный экземпляр WebDriver для каждого потока тестирования.

### Управление драйвером
WebDriver создается перед каждым тестом и закрывается после его завершения. Это предотвращает утечки ресурсов и конфликты между тестами.