# 🏭 Система управления фабрикой пылесосов

Комплексная система для управления производством пылесосов с полным функционалом CRUD операций, сортировки, работы с различными форматами файлов, шифрованием и архивацией данных.

## 📋 Выполненные требования

### ✅ Основные требования (1-17)

1. **Структура main()** - в методе main только создание объектов и вызов методов
2. **Абстрактные классы** - `AbstractProduct`, `AbstractStorage`
3. **List и Map хранилища** - `ListStorage` (ArrayList), `MapStorage` (TreeMap с автосортировкой)
4. **Работа с TXT** - класс `FileHandler` для чтения/записи
5. **Класс модели** - `VacuumCleaner` наследует `AbstractProduct` с полями:
    - id, type, model, manufactureDate (Date), price
    - powerWatts, dustCapacityLiters, filterType, isRobotic, weight
    - Геттеры/сеттеры, toString(), validate()
6. **Валидация данных** - проверка корректности, логирование ошибок в errors.log
7. **Хранение данных** - List и SortedMap (автосортировка по ID)
8. **CRUD операции** - добавление, обновление, удаление с консоли
9. **Итераторы** - использование Iterator для вывода данных
10. **Меню** - отдельный класс `MenuManager` с интерактивным меню
11. **Сортировка** - `SortingUtil` с Comparator и лямбда-выражениями:
    - По ID, цене, мощности, типу, дате, весу, объёму
    - Комплексная сортировка (роботы сначала)
12. **XML** - `XMLHandler` с DOM технологией
13. **JSON** - `JSONHandler` с библиотекой Gson
14. **Шифрование** - `EncryptionUtil` с AES шифрованием
15. **Архивация** - `ArchiveUtil` для ZIP и JAR архивов
16. **UNIT тесты** - `VacuumCleanerTest` с JUnit 5 (17 тестов)
17. **GitHub** - проект готов к загрузке на GitHub

## 🗂️ Структура проекта

```
vacuum-factory/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/vacuumfactory/
│   │           ├── Main.java                    # Главный класс
│   │           ├── model/
│   │           │   ├── AbstractProduct.java     # Абстрактный класс
│   │           │   └── VacuumCleaner.java       # Модель пылесоса
│   │           ├── storage/
│   │           │   ├── AbstractStorage.java     # Абстрактное хранилище
│   │           │   ├── ListStorage.java         # List хранилище
│   │           │   └── MapStorage.java          # Map хранилище
│   │           ├── io/
│   │           │   ├── FileHandler.java         # TXT файлы
│   │           │   ├── XMLHandler.java          # XML файлы
│   │           │   └── JSONHandler.java         # JSON файлы
│   │           ├── util/
│   │           │   ├── SortingUtil.java         # Сортировка
│   │           │   ├── EncryptionUtil.java      # Шифрование
│   │           │   └── ArchiveUtil.java         # Архивация
│   │           └── ui/
│   │               └── MenuManager.java         # Меню приложения
│   └── test/
│       └── java/
│           └── com/vacuumfactory/test/
│               └── VacuumCleanerTest.java       # UNIT тесты
├── pom.xml                                       # Maven конфигурация
├── vacuums.txt                                   # Примеры данных
└── README.md                                     # Документация
```

## 🚀 Запуск проекта

### Требования
- Java 11 или выше
- Maven 3.6+

### Установка и запуск

```bash
# Клонирование репозитория
git clone https://github.com/yourusername/vacuum-factory.git
cd vacuum-factory

# Компиляция
mvn clean compile

# Запуск
mvn exec:java -Dexec.mainClass="com.vacuumfactory.Main"

# Или напрямую через Java
javac -d bin src/main/java/com/vacuumfactory/**/*.java
java -cp bin com.vacuumfactory.Main
```

### Запуск тестов

```bash
mvn test
```

### Создание JAR архива

```bash
# JAR с зависимостями
mvn package

# Запуск JAR
java -jar target/vacuum-factory-1.0.0-jar-with-dependencies.jar
```

## 💡 Использование

### Главное меню

```
╔═══════════════════════════════════════╗
║  СИСТЕМА УПРАВЛЕНИЯ ФАБРИКОЙ ПЫЛЕСОСОВ ║
╚═══════════════════════════════════════╝
1. Добавить пылесос
2. Редактировать пылесос
3. Удалить пылесос
4. Показать все пылесосы
5. Найти по ID
6. Сортировка
7. Работа с файлами
8. Безопасность и архивация
9. Выход
```

### Форматы файлов

#### TXT (разделитель - точка с запятой)
```
1;Робот;RoboClean X5;1800;0.60;HEPA;true;3.50;15.03.2024;25000.00
```

#### XML
```xml
<vacuums>
  <vacuum>
    <id>1</id>
    <type>Робот</type>
    <model>RoboClean X5</model>
    <powerWatts>1800</powerWatts>
    ...
  </vacuum>
</vacuums>
```

#### JSON
```json
{
  "vacuums": [
    {
      "id": 1,
      "type": "Робот",
      "model": "RoboClean X5",
      "powerWatts": 1800,
      ...
    }
  ]
}
```

## 🔧 Функциональность

### Валидация данных
- Автоматическая очистка некорректных данных
- Логирование ошибок в `errors.log`
- Проверка диапазонов значений

### Сортировка (с лямбда-выражениями)
```java
// По цене
list.sort(Comparator.comparingDouble(VacuumCleaner::getPrice));

// Комплексная: роботы сначала, затем по цене
list.sort(Comparator.comparing(VacuumCleaner::isRobotic).reversed()
    .thenComparingDouble(VacuumCleaner::getPrice));
```

### Шифрование
- AES 128-bit шифрование
- Автоматическая генерация ключа
- Сохранение ключа в `secret.key`

### Архивация
- ZIP архивы
- JAR архивы
- Поддержка множественных файлов

## 📊 Примеры данных

Проект содержит 10 примеров пылесосов различных типов:
- Роботы-пылесосы (RoboClean X5, SmartBot AI, Navigator Plus, EcoBot Green)
- Вертикальные (StandUp Pro, PowerMax V8)
- Промышленные (Heavy Duty 3000, Industrial Pro)
- Моющие (WashMaster 2000)
- Ручные (Compact Mini)

## 🧪 Тестирование

17 UNIT тестов покрывают:
- Создание объектов
- Валидацию данных
- CRUD операции
- Работу с хранилищами
- Сортировку
- Геттеры/сеттеры

Запуск всех тестов:
```bash
mvn test
```

## 📦 Зависимости

- **JUnit 5** (5.9.3) - тестирование
- **Gson** (2.10.1) - работа с JSON
- Встроенные Java библиотеки для XML (DOM), шифрования (javax.crypto), архивации (java.util.zip)

## 🔐 Безопасность

- AES шифрование файлов
- Валидация всех входных данных
- Логирование ошибок
- Защита от некорректных данных

