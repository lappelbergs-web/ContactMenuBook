# Kontaktbok, Java

Kontaktbok som körs i terminalen. Man lägger till, listar, visar, ändrar och tar
bort kontakter, och allt sparas i `contacts.json` mellan körningarna.

Individuell uppgift i Java, nivå G och VG.

## Krav för att köra

| Verktyg | Version | Varför |
|---|---|---|
| JDK | 25 | koden använder `IO.println` / `IO.print` (`java.lang.IO`, nytt i Java 25) |
| Maven | 3.9+ | bygge och körning |

## Köra

```
mvn -q exec:java
```

Körs från projektmappen. `contacts.json` skapas i samma mapp och laddas
automatiskt nästa gång programmet startar.

## Menyn

| Val | Gör | Nivå |
|---|---|---|
| 1 | Lägg till kontakt (namn, e-post, telefon) | G |
| 2 | Visa alla kontakter numrerade | G |
| 3 | Visa en kontakt med alla uppgifter | VG |
| 4 | Ändra en kontakt | VG |
| 5 | Ta bort en kontakt | VG |
| 0 | Avsluta | G |

Val 3 till 5 visar listan först och frågar sedan efter numret.

## Klasser

| Fil | Ansvar |
|---|---|
| `Main.java` | startar programmet, 7 rader |
| `Menu.java` | meny-loop, inmatning, validering, utskrifter |
| `models/Contact.java` | en kontakt, med privata fält och getters/setters |
| `models/ContactBook.java` | `ArrayList<Contact>`, dubblettkontroll, spara/ladda JSON |

Paket: `se.ecutbildning.leo` (skolans domän `ecutbildning.se` omvänd).

## Validering

| Fält | Regel | Felmeddelande |
|---|---|---|
| Namn | får inte vara tomt | `Name cannot be empty.` |
| E-post | `namn@domän.toppdomän` | `Invalid email format (example: name@example.com).` |
| Telefon | börjar med siffra (eller `+`), 7-15 tecken, mellanslag och bindestreck går bra | `Invalid phone number (7-15 characters: ...)` |
| Menyval | måste vara en siffra, och måste finnas i menyn | `Please enter a valid number.` / `Unknown choice: 9` |
| Kontaktnummer | måste finnas i listan | `No contact with number 99` |

Samma kontakt går inte att lägga till två gånger: om namn, e-post och telefon är
identiska (skiftlägesokänsligt) stoppas det med `This contact already exists.`
Två olika personer med samma namn går bra, det är inte ett fel.

## Lagring

Formatet är en JSON-lista med pretty print via Gson. Filen skrivs efter varje
ändring (lägg till, ändra, ta bort) och läses in när programmet startar.

Saknas filen blir listan tom, vilket är normalt första körningen. Är den trasig
eller i fel format skrivs `Could not load contacts: ...` ut och programmet
fortsätter med tom lista i stället för att krascha.

## Felhantering

- Tom lista ger `No contacts yet.` i stället för en tom utskrift.
- Skriver man text där en siffra förväntas frågar programmet igen.
- Siffror utanför listan (0, -5, 99) ger `No contact with number X`.
- Tar input slut (Ctrl+D) skrivs `Input ended.` och `Goodbye!`, ingen stacktrace.
- Allt inmatat trimmas, och e-post sparas i gemener.

## Medvetna begränsningar

Namnlängd har inget tak, eftersom uppgiften inte kräver det. Det finns inte
heller något skydd mot att `contacts.json` skrivs över med fel data, filen ägs
av programmet.

Meddelandena och menyn är på engelska. Koden och den här README:n är den
svenska dokumentationen.
