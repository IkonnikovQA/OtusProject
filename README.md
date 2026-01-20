# Wishlist Automation Project

## Архитектура проекта

Проект представляет собой фреймворк автоматизированного тестирования для веб-приложения "Список желаний". Архитектура основана на паттерне Page Object Model (POM) для лучшей организации и поддержки кода тестов.

### Структура проекта

```
src/
├── main/
│   └── java/wishlist/
│       ├── pages/           # Классы Page Object для различных страниц
│       │   ├── BasePage.java          # Базовый класс для всех страниц
│       │   ├── CreateGiftModal.java   # Модальное окно создания подарка
│       │   ├── CreateWishlistModal.java # Модальное окно создания списка желаний
│       │   ├── LoginPage.java         # Страница входа
│       │   ├── RegistrationPage.java  # Страница регистрации
│       │   ├── WishlistDetailsPage.java # Страница деталей списка желаний
│       │   └── WishlistsPage.java     # Страница списков желаний
│       └── utils/           # Утилиты и вспомогательные классы
│           ├── TestDataManager.java   # Управление тестовыми данными
│           └── WebDriverFactory.java  # Фабрика WebDriver
└── test/
    └── java/wishlist/tests/ # Классы тестов
        ├── BaseTest.java              # Абстрактный базовый класс для всех тестов
        ├── AuthTest.java              # Тесты аутентификации пользователя
        ├── WishlistTest.java          # Тесты функционала списков желаний
        └── assertions/                # Классы для проверок
            └── WishlistAssertions.java # Пользовательские утверждения для списков желаний
```

### Компоненты

#### Page Objects
Каждая страница приложения представлена отдельным классом, содержащим элементы управления и методы взаимодействия с ними. Все классы находятся в пакете `wishlist.pages`.

- `BasePage.java`: Базовый класс для всех страниц, содержащий общие элементы и методы
- `CreateGiftModal.java`: Модальное окно для создания подарка
- `CreateWishlistModal.java`: Модальное окно для создания списка желаний
- `LoginPage.java`: Страница входа в систему
- `RegistrationPage.java`: Страница регистрации нового пользователя
- `WishlistDetailsPage.java`: Страница с деталями конкретного списка желаний
- `WishlistsPage.java`: Страница со списками желаний пользователя

#### Утилиты
- `WebDriverFactory.java`: Фабрика для создания экземпляров WebDriver с поддержкой потокобезопасности через ThreadLocal
- `TestDataManager.java`: Управление тестовыми данными и параметрами из внешнего файла конфигурации

#### Тесты
- `BaseTest.java`: Абстрактный базовый класс для всех тестов, содержит общую логику инициализации драйвера
- `AuthTest.java`: Тесты аутентификации пользователя
- `WishlistTest.java`: Тесты функционала списков желаний
- `WishlistAssertions.java`: Пользовательские утверждения (assertions) для проверки состояния списков желаний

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
#Test Data
test.email=testUser1768293582733@example.com
test.username=testUser1768293582733
```

3. Также можно задать настройки через системные свойства при запуске:
- `browser` - Браузер для запуска тестов (chrome, firefox), по умолчанию chrome
- `base.url` - URL тестируемого приложения, по умолчанию https://wishlist.otus.kartushin.su
- `test.username` - Имя пользователя для тестов
- `test.password` - Пароль пользователя для тестов
- `test.email` - Email пользователя для тестов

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

#### Запуск через shell-скрипт:
```bash
./run_tests.sh [браузер] [удаленный запуск] [URL удаленного сервера]
# Примеры:
./run_tests.sh                    # Запуск в Chrome локально
./run_tests.sh firefox            # Запуск в Firefox локально
./run_tests.sh chrome true        # Запуск в Chrome на удаленном сервере
./run_tests.sh chrome true http://my-remote-hub:4444/wd/hub  # Запуск в Chrome на указанном удаленном сервере
```

### Параметры запуска

- `baseUrl` - URL тестируемого приложения
- `browser` - Браузер для запуска тестов (chrome, firefox)
- `remote` - Использовать удаленный WebDriver (true/false)
- `remote.url` - URL удаленного сервера WebDriver
- `headless` - Запускать браузер в фоновом режиме (true/false)

### Отчеты

После выполнения тестов отчеты генерируются в директории `build/reports/tests/test/`

## Особенности реализации

### Потокобезопасность
Для обеспечения корректной работы при параллельном выполнении тестов используется ThreadLocal в классе WebDriverFactory, что гарантирует уникальный экземпляр WebDriver для каждого потока тестирования.

### Управление драйвером
WebDriver создается перед каждым тестом и закрывается после его завершения. Это предотвращает утечки ресурсов и конфликты между тестами.

### Управление зависимостями
Проект использует следующие основные зависимости:
- Selenium WebDriver 4.15.0 для автоматизации браузера
- JUnit 5 для написания и запуска тестов
- Log4j 2.x для логирования
- WebDriverManager для автоматического управления драйверами браузеров