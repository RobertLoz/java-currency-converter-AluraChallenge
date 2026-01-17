README.md

*Java Currency Converter
A simple Java console application that converts currencies using real-time exchange rates from a public API.  
This project was built as part of a learning challenge to practice API consumption, JSON parsing, and basic Java programming.

---
*Features
- Connects to an external Exchange Rate API
- Sends HTTP requests using Java HttpClient
- Parses JSON responses using Gson
- Converts between different currencies
- User-friendly console menu
---
*Technologies Used

- Java 11+
- HttpClient (java.net.http)
- Gson (JSON parsing)
- ExchangeRate API

---
*How It Works

1. The program sends an HTTP request to the Exchange Rate API.
2. The API returns exchange rates in JSON format.
3. Gson parses the JSON response into Java objects.
4. The user selects the currencies and amount to convert.
5. The program calculates and displays the converted value.

---
*How to Run
1. Clone the repository:

```bash
git clone https://github.com/RobertLoz/java-currency-converter-AluraChallenge.git
