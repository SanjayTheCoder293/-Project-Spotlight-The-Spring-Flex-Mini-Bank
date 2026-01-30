🚀 Project Spotlight: The "Spring-Flex" Mini Bank

This application demonstrates the core power of Spring Boot: turning simple Java classes into a live, interactive Web API with minimal configuration.
🏗️ The Architectural Breakdown

1. The Model (UserAccount.java):

    Encapsulation: You’ve correctly used private fields with public getters/setters, protecting the data integrity.

    Dynamic History: By using List<Integer> wrapped in an ArrayList, you’ve solved the "Fixed Array" problem. Your transaction history can now grow infinitely as the user deposits money.

    The "Pro" Touch: Using new ArrayList<>(transactions) in the constructor is a senior-level move. It prevents the UnsupportedOperationException that happens when trying to modify a fixed-size list from Arrays.asList.

2. The Controller (BankController.java):

    State Management: By using static variables, you’ve ensured that the "Bank's Vault" stays open and remembers the balance even as different users hit different URLs.

    Endpoint Flexibility: The /deposit endpoint uses @RequestParam, allowing the API to be dynamic. It’s not just "Deposit 100"; it’s "Deposit X for User Y."

    JSON Serialization: Since you return UserAccount[], Spring Boot automatically invokes the Jackson Library to transform your Java objects into clean JSON for the browser.

3. The Ignition (BankAppsApplication.java):

    The @SpringBootApplication annotation is doing the heavy lifting—triggering the Component Scan that finds your Controller and starting the Embedded Tomcat Server on port 8080.

🔍 Key Learning Points from this Code

    Type Casting: You handled the conversion from double amount to int for the transaction list—essential for keeping the data types clean.

    Case Sensitivity: Using .equalsIgnoreCase() makes your API user-friendly. Whether a user types "sanjay" or "SANJAY", your bank handles it.

    Logic Flow: You’ve implemented a "Check-then-Act" pattern. First, find the target account; only if it exists, perform the math.

🌟 What’s Next for this App?

If you want to take this to an Intermediate/Advanced level, here is the path:

    Move to Service Layer: Move the if-else and math logic into a BankService class.

    Use a Map: Replace the if-else blocks with a HashMap<String, UserAccount> for O(1) lookup speeds.

    Persistence: Currently, if you restart Eclipse, the money disappears! The next step is adding Spring Data JPA to save these accounts into an H2 or MySQL database.
