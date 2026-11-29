# Altered Reality — архитектура систем

## Технологии
- Forge 1.20.1 / Forge 47.2.0.
- Java 17.
- Регистрация через Forge Deferred Registers.
- Persistent NBT для серверных состояний игрока.
- Клиентские визуальные эффекты отделены от серверной логики.

## Точки входа

| Класс | Назначение |
|---|---|
| AlteredReality.java | Главный класс и регистрация |
| registry/ModBlocks.java | Регистрация блоков |
| registry/ModItems.java | Регистрация предметов |
| registry/ModEffects.java | Регистрация эффектов |
| registry/ModCreativeTabs.java | Творческая вкладка |
| client/ClientSetup.java | Клиентская настройка |
| client/PerceptionClientEffects.java | Частицы изменённого восприятия |

## Зависимость и толерантность

Файл: system/AddictionEvents.java

- Корневой NBT: AlteredRealitySubstanceState.
- Состояния разделяются по игровым классам.
- Для класса хранятся dependence, tolerance и abstinenceTicks.
- Повторное использование повышает зависимость и толерантность.
- Воздержание постепенно снижает оба значения.
- При достаточной зависимости и длительном воздержании появляются эффекты абстиненции.
- Острая нагрузка хранится отдельно в acuteLoad.
- Стимуляторный спад может быть запланирован на будущее.
- Данные копируются при PlayerEvent.Clone.

Ключевые методы: recordUse, scheduleStimulantCrash, getDependence, getTolerance, relieveAcuteRisk.

## Стресс

Файл: system/StressSystem.java

- Корневой NBT: AlteredRealityStress.
- Значение скрыто и не отображается на HUD.
- Получение положительного количества опыта снижает стресс.
- Разрушение блока добавляет нагрузку.
- Серверный PlayerTickEvent учитывает бег, голод, воздух, грозу, работу и движение.
- Восстановление: сытость, спокойное приседание на месте, рыбалка, езда верхом, сон и временное облегчение.
- Высокий стресс может вызывать случайные краткие эффекты.
- Сон при высоком стрессе иногда не удаётся.
- Bad trip временно удерживает стресс почти на максимуме.
- Абстиненция повышает стресс до максимума.

Ключевые методы: get, relieve, triggerBadTrip, forceWithdrawalStress.

## Профили предметов

| Класс | Файл | Роль |
|---|---|---|
| OpioidMedicineItem | item/OpioidMedicineItem.java | Профили морфина, кодеина и фентанила |
| StimulantItem | item/StimulantItem.java | Профили стимуляторов и отложенный спад |
| FictionalSubstanceItem | item/FictionalSubstanceItem.java | Перцептивные и другие игровые профили |
| StabilizerInjectorItem | item/StabilizerInjectorItem.java | Снятие острого риска |

Предметы используют общие системы состояния, чтобы не дублировать логику в каждом профиле.

## Эффекты

Каталог: registry/ModEffects.java

- Altered Perception
- Crash
- Paranoia
- Opioid Analgesia
- Respiratory Depression
- Apnea
- Overdose

Реализации отдельных эффектов находятся в effect/.

## Клиентское восприятие

Файл: client/PerceptionClientEffects.java. Клиентский тик проверяет эффекты изменённого восприятия и паранойи и создаёт частицы вокруг игрока. Это визуализация, а не источник серверного состояния.

## Лаборатория и ресурсы
- block/LaboratoryTableBlock.java — блок лабораторного стола, наследующий поведение ванильного CraftingTableBlock.
- block/PapaverCropBlock.java — выращиваемая культура.
- data/alteredreality/recipes/ — игровые рецепты.
- assets/alteredreality/models/ — модели.
- assets/alteredreality/blockstates/ — состояния блоков.
- assets/alteredreality/textures/ — текстуры.
- assets/alteredreality/lang/ — локализации.

## Архитектурные правила
1. Состояния, влияющие на мир, изменяются на сервере.
2. Клиентские эффекты не являются источником истины для состояния игрока.
3. Новые предметы по возможности используют общие профили и системные методы.
4. Все новые игровые строки добавляются в обе локализации.
5. При изменении NBT учитывать существующие сохранения.
6. Рецепты — вымышленные игровые абстракции, не реальные процедуры изготовления.
7. Эффекты проверять в одиночной игре и на выделенном сервере.
