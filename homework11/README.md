# Java Design Patterns

Проект выполнен на Java 19. Сборка осуществляется через Maven.

## Запуск тестов
Для запуска всех unit-тестов в проекте выполните в терминале корневой папки команду:
```bash
mvn test
```

## Расположение файлов
- Контракт и базовая реализация: `DataService`, `InMemoryDataService`, `DataServiceDecorator`
  Тесты: `BasicServiceAndDecoratorTests`
- Валидация: `ValidationDataServiceDecorator`
  Тесты: `ValidationDecoratorTests`
- Кэширование и стратегии: `CachePolicy`, `CachePolicies`, `CachingDataServiceDecorator`
  Тесты: `CachingDecoratorAndStrategyTests`
- Логирование и метрики: `LogSink`, `MetricSink`, `LoggingDataServiceDecorator`, `MetricsDataServiceDecorator`
  Тесты: `LoggingAndDataDecoratorsTests`
- События: `DataEvent`, `DataOperation`, `DataServiceListener`, `ObservableDataServiceDecorator`
  Тесты: `ObservableDecoratorTests`
- Интеграционные тесты собранной цепочки: `IntegrationTests`

## Порядок декораторов
Порядок: **Validation -> Logging -> Metrics -> Observable -> Caching -> InMemoryDataService**

- **Validation снаружи** некорректный вызов отклоняется сразу

- **Logging и Metrics перед Observable и Caching** логи и метрики создаются для каждого корректного вызова клиента

- **Observable после Metrics и перед Caching** события публикуются по итогам успешного изменения данных, но не по обращению к кэшу

- **Caching ближе всего к хранилищу** он кэширует результаты `InMemoryDataService` и инвалидируется при изменениях

## Ограничения
Потокобезопасность не обеспечивается

- В `InMemoryDataService` и `CachingDataServiceDecorator` используется обычный `HashMap`
  При одновременной записи из нескольких потоков это может привести к повреждению данных или повреждению внутреннего состояния карты

- В `ObservableDataServiceDecorator` используется `ArrayList`
  Одновременное добавление/удаление слушателей из разных потоков может вызвать состояние гонки

- В `CachingDataServiceDecorator` есть составные действия (проверка кэша, запись в кэш, обращение к делегату)
  При параллельных вызовах в кэше может остаться устаревшее значение

## Ответы на вопросы

1) `Validation` расположен снаружи чтобы сразу отклонять некорректные вызовы

2) Если `Metrics Decorator` поместить внутрь `Caching Decorator`
   То метрики будут измерять только те вызовы, которые дошли до хранилища (промахи кэша и мутации)
   Обращения, обслуженные из кэша, в метрики не попадут
   По ним нельзя будет оценить ни число запросов, ни эффективность кэша

3) `CachePolicy` предоставляет алгоритм принятия уже известных действий, но она не предназначена для создания новых

4) `Decorator` отвечает за добавление поведения к сервису без изменения самого сервиса (оборачивание интерфейса)
   `Observer` отвечает за то, что этот код делает (оповещение слушателей)

5)

- `InMemoryDataService`: заменить `HashMap` на `ConcurrentHashMap` / синхронизировать методы

- `CachingDataServiceDecorator`: заменить `HashMap` на `ConcurrentHashMap`
   сделать атомарными составные операции (проверка кэша, запись в кэш, обращение к делегату)

- `ObservableDataServiceDecorator`: заменить `ArrayList` на `CopyOnWriteArrayList`
   Или синхронизировать методы + копию для уведомления брать под синхронизацией

- `LogSink` и `MetricSink`: реализации должны быть потокобезопасными (вызываются из разных потоков)
