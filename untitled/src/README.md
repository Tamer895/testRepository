# Algorithms and Data Structures — Java

Week 3–4: Physical Data Structures и Stack. Queue и Heap не включены.

Все программы самостоятельны и содержат собственный public static void main(String[] args). Нужен JDK 17 или новее. Имя файла должно соответствовать имени public class.

Для запуска выбранного примера из папки с исходниками:

```bash
javac ArrayExample.java
java ArrayExample
```

Можно также открыть каталог в IntelliJ IDEA и запустить main нужного класса. В задачах Balanced Brackets, Postfix и Undo используется ArrayDeque исключительно как стек. Примеры учебные; для Postfix предполагается, что числа и результаты арифметических операций помещаются в int, а для рекурсии используется небольшой неотрицательный аргумент.

## Содержание

1. Array — `ArrayExample.java`
2. Two Pointers — `TwoPointers.java`
3. Dynamic Array — `DynamicArray.java`
4. ArrayList — `ArrayListExample.java`
5. Singly Linked List — `SinglyLinkedList.java`
6. Doubly Linked List — `DoublyLinkedList.java`
7. Circular Linked List + Josephus — `CircularLinkedList.java`
8. Multiply Linked List — `MultiplyLinkedList.java`
9. Fast and Slow Pointers — `FastSlowPointers.java`
10. Merge Sorted Lists — `MergeSortedLists.java`
11. LRU Cache — `LRUCache.java`
12. Fixed Array Stack — `FixedArrayStack.java`
13. Dynamic Array Stack — `DynamicArrayStack.java`
14. Linked List Stack — `LinkedListStack.java`
15. Balanced Brackets — `BalancedBrackets.java`
16. Postfix Evaluation — `PostfixEvaluation.java`
17. Call Stack — `CallStackExample.java`
18. Undo — `UndoExample.java`
19. Two Stacks in One Array — `TwoStacksOneArray.java`

## 1. Array

**Файл:** `ArrayExample.java`

Обычный массив: доступ по индексу, линейный поиск, вставка и удаление со сдвигом. Java не предоставляет прямой доступ к адресам памяти.

**Сложность:** Доступ O(1), поиск и сдвиг O(n).

## 2. Two Pointers

**Файл:** `TwoPointers.java`

Разворот массива и удаление дубликатов из отсортированного массива на месте.

**Сложность:** O(n) времени, O(1) дополнительной памяти без учёта вывода.

## 3. Dynamic Array

**Файл:** `DynamicArray.java`

Собственная реализация динамического массива: size, capacity, grow, get/set, push/pop, вставка и удаление.

**Сложность:** PushBack O(1) амортизированно и O(n) при расширении.

## 4. ArrayList

**Файл:** `ArrayListExample.java`

Стандартный динамический массив Java: add, remove, get, size.

**Сложность:** Доступ O(1), add в конец O(1) амортизированно.

## 5. Singly Linked List

**Файл:** `SinglyLinkedList.java`

Односвязный список: head, tail, поиск, доступ по индексу, вставка, удаление, разворот.

**Сложность:** Вставка в начало или конец O(1), поиск и разворот O(n).

## 6. Doubly Linked List

**Файл:** `DoublyLinkedList.java`

Двусвязный список: обход в обе стороны, вставка и удаление известного узла.

**Сложность:** Вставка и удаление известного узла O(1).

## 7. Circular Linked List + Josephus

**Файл:** `CircularLinkedList.java`

Кольцевой связный список и задача исключения каждого k-го участника.

**Сложность:** O(nk) времени, O(n) памяти.

## 8. Multiply Linked List

**Файл:** `MultiplyLinkedList.java`

Одни и те же объекты студентов образуют две цепочки: по имени и по GPA.

**Сложность:** Обход каждой цепочки O(n); ссылки в примере заданы заранее.

## 9. Fast and Slow Pointers

**Файл:** `FastSlowPointers.java`

Нахождение середины списка и обнаружение цикла алгоритмом Флойда.

**Сложность:** O(n) времени, O(1) дополнительной памяти.

## 10. Merge Sorted Lists

**Файл:** `MergeSortedLists.java`

Объединение отсортированных списков путём изменения ссылок.

**Сложность:** O(n+m) времени, O(1) дополнительной памяти.

## 11. LRU Cache

**Файл:** `LRUCache.java`

Кеш с вытеснением давно не использованного элемента через двусвязный список и HashMap.

**Сложность:** Доступ O(1) в среднем.

## 12. Fixed Array Stack

**Файл:** `FixedArrayStack.java`

Стек фиксированного размера с обработкой overflow и underflow.

**Сложность:** Все операции O(1).

## 13. Dynamic Array Stack

**Файл:** `DynamicArrayStack.java`

Стек на ArrayList с push, pop, peek, size, isEmpty.

**Сложность:** Push O(1) амортизированно, остальные операции O(1).

## 14. Linked List Stack

**Файл:** `LinkedListStack.java`

Стек на односвязном списке, head используется в качестве top.

**Сложность:** Все операции O(1).

## 15. Balanced Brackets

**Файл:** `BalancedBrackets.java`

Проверка корректности скобок через ArrayDeque, используемый как стек.

**Сложность:** O(n) времени и O(n) памяти.

## 16. Postfix Evaluation

**Файл:** `PostfixEvaluation.java`

Вычисление выражения в обратной польской записи с помощью стека.

**Сложность:** O(n) времени и O(n) памяти по длине выражения.

## 17. Call Stack

**Файл:** `CallStackExample.java`

Рекурсивный факториал и отображение порядка вызовов и возвратов.

**Сложность:** O(n) времени и O(n) памяти стека вызовов.

## 18. Undo

**Файл:** `UndoExample.java`

Отмена действий в простом редакторе через стек предыдущих состояний.

**Сложность:** Затраты на изменение текста зависят от его длины.

## 19. Two Stacks in One Array

**Файл:** `TwoStacksOneArray.java`

Два независимых стека в общем массиве, растущие навстречу друг другу.

**Сложность:** Push и pop O(1).

