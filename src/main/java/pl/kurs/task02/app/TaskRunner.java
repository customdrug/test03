package pl.kurs.task02.app;

import pl.kurs.task02.services.JavaWorkAnalyzer;

import java.io.File;

public class TaskRunner {

    public static void main(String[] args) {

        ///Zadanie 02:
        /// Zobaczymy kiedy pracujesz, zrob mi ladne zestawienie NAZWA DNIA TYGODNIA -> ILOSC stworzonych plikow
        ///java tego dnia tygodnia (uzyj katalogu w ktorym masz projekty java)
        /// i wklej wynik w komentarz zebym widzial w jakie dni tygodnia najwiecej pracujesz ;)



        File directory = new File("C:\\Users\\fido\\IdeaProjects");

        JavaWorkAnalyzer.printWeeklyWorkSummary(directory);

        //MONDAY -> 47
        //TUESDAY -> 90
        //WEDNESDAY -> 49
        //THURSDAY -> 46
        //FRIDAY -> 76
        //SATURDAY -> 52
        //SUNDAY -> 17

        //to rozwiazanie zakłada zgodnie z poleceniem, że głównym zadaniem jest printowanie info do konsoli.
        //w klasie JavaWorkAnalyzer jest prywatna
        //metoda zwracająca mapę dni do ilości utworzonych plików o rozszerzeniu .java
        //jeśli zależałoby nam na uzyskaniu dostępu do obiektu mapy do innych uzytecznosci lub testów(tylko do sprawdzania
        //bo zrobiłem je niemutowalne) Zrobiłbym to tak, że metoda countCreatedFilesByTheDayOfWeek() byłaby publiczna,
        // utworzył obiekt mapy, zmienił metode printprintWeeklyWorkSummary() aby nie tworzyła obiektu mapy wewnątrz i
        // w argumencie przekazywała te mape zamiast File directory albo po prostu zrobił for each po prostu na mapie.






    }
}
