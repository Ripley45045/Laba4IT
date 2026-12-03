# Лабораторная работа 4: Контракты equals, hashCode и HashMap

Условие: [`assignments/lab04-hash-table.md`](../assignments/lab04-hash-table.md).

Из корня репозитория запустите:

```bash
./mvnw -pl lab04 test
```

Windows PowerShell: `.\\mvnw.cmd -pl lab04 test`.

Основной код размещайте в `src/main/java/edu/course/lab04/`, тесты — в `src/test/java/edu/course/lab04/`. В начале каждого Java-файла укажите `package edu.course.lab04;`.

Модуль независим от остальных лабораторных. Если нужны модели из предыдущей работы, перенесите и при необходимости адаптируйте только нужные классы в этот модуль. Начальная успешная сборка не является выполнением задания: создайте реализацию и собственные тесты по условию.

## Что реализовано (вариант «Программная инженерия»)

Подготовительная часть: `Book` (равенство по ISBN) и `BookTest`.

Основная часть:

- `IssueId` — неизменяемый ключ; значимые поля `projectCode` и `number` используются и в `equals`, и в `hashCode`;
- `ProjectTask` — минимальная модель значения;
- `IssueRegistry` — композиция с `HashMap<IssueId, ProjectTask>`: `put` / `get` / `remove` / `containsKey` / `size`;
- `IssueIdTest`, `IssueRegistryTest` — контракт ключа и операции;
- `HashMapExperimentsTest` — коллизия с одинаковым `hashCode` и эксперимент с изменяемым ключом (только в тестах).
