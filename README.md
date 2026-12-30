# Binary Tree

`Java 21` `JavaFX` `TCP Sockets` `Multithreading` `Maven` `JUnit 5`

Aplikacja klient–serwer umożliwiająca wykonywanie operacji na drzewach BST.
Użytkownik może dodawać, usuwać i wyszukiwać elementy oraz wyświetlać
aktualną strukturę drzewa.

Serwer obsługuje wielu klientów jednocześnie, tworząc osobny wątek dla
każdego z nich. Klienci współdzielą drzewa, a dostęp do nich jest
synchronizowany za pomocą `synchronized`.

Drzewo zostało zaimplementowane z wykorzystaniem typów generycznych.
Aplikacja obsługuje typy Integer, Double, String oraz własny typ Person.

## GUI

<img src="binarytree.png" width="650" alt="Binary Tree GUI">

## Uruchomienie

Potrzebna jest Java 21.

1. Otwórz projekt w IntelliJ IDEA i załaduj zależności Mavena.
2. Uruchom klasę `Server` przyciskiem Run.
3. W panelu Maven wybierz Plugins → javafx → javafx:run.
4. W oknie aplikacji kliknij „Połącz z serwerem”.

Można uruchomić kilku klientów jednocześnie. Element dodany przez
jednego z nich będzie widoczny u pozostałych po kliknięciu Draw.

Dla typu Person dane należy podawać w formacie `Marek_25`,
gdzie 25 oznacza wiek. Osoby są porównywane według wieku.

## Testy

W IntelliJ IDEA otwórz panel Maven, rozwiń Lifecycle i kliknij dwukrotnie test.

Testy można również uruchomić z terminala poleceniem `mvn test`
(po zainstalowaniu Mavena).

Testy obejmują dodawanie, usuwanie i wyszukiwanie elementów,
wyświetlanie drzewa oraz porównywanie obiektów klasy Person.