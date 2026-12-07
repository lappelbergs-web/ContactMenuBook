# ContactMenuBook

Kontaktbok i konsolen, skriven i Java. Lägg till, visa, ändra och ta bort
kontakter. Allt sparas i en JSON-fil mellan körningarna.

## Krav
- JDK 25 (koden använder `IO.println` från `java.lang.IO`)
- Maven 3.9+

## Kör
```
mvn -q compile
java -cp target/classes se.jensen.leo.Main
```

## Funktioner
- Meny: lägg till, lista alla, visa en, ändra, ta bort, avsluta
- Validering: namn krävs, e-postformat, telefon 7-15 siffror
- Nekar dubbla namn och dubbla e-postadresser
- Sparas i `contacts.json` (Gson, pretty print) efter varje ändring
- Saknad eller trasig fil ger ett felmeddelande, programmet kraschar inte

## Filer
- `Main.java` - startpunkt
- `Menu.java` - meny, inmatning och validering
- `models/Contact.java` - namn, e-post, telefon
- `models/ContactBook.java` - kontaktlista, dubbletter, spara/ladda JSON

`contacts.json` skapas i mappen du kör ifrån.
