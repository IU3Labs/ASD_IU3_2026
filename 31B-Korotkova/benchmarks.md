# Бенчмарки ЛР2

OpenJDK 21.0.13, Linux x86_64. Вход — случайные целые числа (seed 9), одинаковые для всех структур. Два прогревочных и пять измеряемых запусков, System.nanoTime, среднее время целого цикла. Создание входа не входит в замеры.

| Структура | Операция | N | Среднее, мс |
|---|---|---:|---:|
| PriorityQueueCustom min | add + poll | 10000 | 3.791 |
| java.util.PriorityQueue min | add + poll | 10000 | 2.563 |
| PriorityQueueCustom max | add + poll | 10000 | 4.155 |
| HashMapCustom | put + get | 10000 | 2.282 |
| java.util.HashMap | put + get | 10000 | 1.541 |
| PriorityQueueCustom min | add + poll | 50000 | 17.871 |
| java.util.PriorityQueue min | add + poll | 50000 | 12.207 |
| PriorityQueueCustom max | add + poll | 50000 | 16.117 |
| HashMapCustom | put + get | 50000 | 11.714 |
| java.util.HashMap | put + get | 50000 | 5.725 |
| PriorityQueueCustom min | add + poll | 100000 | 35.146 |
| java.util.PriorityQueue min | add + poll | 100000 | 28.833 |
| PriorityQueueCustom max | add + poll | 100000 | 37.755 |
| HashMapCustom | put + get | 100000 | 48.319 |
| java.util.HashMap | put + get | 100000 | 44.330 |

Min- и max-кучи имеют одинаковую асимптотику; на 100000 элементов max оказался немного медленнее (37.755 против 35.146 мс), что может объясняться порядком сравнений и прогревом JVM. Библиотечная очередь в этом запуске быстрее собственной. Хеш-таблица с открытой адресацией хранит два массива, а стандартная также использует объекты узлов; это может влиять на память и локальность, но объём памяти непосредственно не измерялся. Различия времени зависят от коллизий, перераспределения и работы сборщика мусора.
