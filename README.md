# Лабораторная работа 10. UML-моделирование и реинжиниринг

Система: "Университетская информационная система".

## Состав
- src/ — исходный код на Java (сгенерирован из модели Visual Paradigm и доработан вручную)
- model/University System.vpp — модель Visual Paradigm
- model/*.png — экспорт диаграмм
- screenshots/run.png — результат компиляции и выполнения

## Диаграммы
- Диаграмма классов (исходная): model/class-diagram-initial.png
- Диаграмма классов (обратный инжиниринг из кода): model/class-diagram-reverse.png
- Диаграмма прецедентов: model/usecase-diagram.png
- Диаграмма последовательностей ("Принять участие в проекте"): model/sequence-diagram.png
- Диаграмма активностей ('Прикрепиться к кафедре"): model/activity-diagram.png

## Запуск
Открыть проект в IntelliJ IDEA и запустить Main. Программа запрашивает данные
с клавиатуры (университет, факультет, кафедра, декан, курс, проект) и выводит структуру.

## Результат выполнения
![](screenshots/run.png)

## Диаграммы

### Диаграмма классов (исходная модель)

![](model/class-diagram-initial.png)

### Диаграмма классов (обратный инжиниринг)

![](model/class-diagram-reverse.png)

### Диаграмма прецедентов

![](model/usecase-diagram.png)

### Диаграмма последовательностей

![](model/sequence-diagram.png)

### Диаграмма активностей

![](model/activity-diagram.png)
