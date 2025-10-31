public class mainApp {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иван", "12345678");
        phoneBook.add("Иван", "12345678131");
        phoneBook.add("Олег", "12348");
        phoneBook.add("Ерс", "5678");
        phoneBook.find("Иван");
        phoneBook.find("Олег");
        phoneBook.find("Ерс");
        phoneBook.containsPhoneNumber("5678");
        phoneBook.containsPhoneNumber("12345678");
        phoneBook.containsPhoneNumber("56");
    }
}
