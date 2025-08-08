import java.util.*;

public class PhoneBook {
    private Map<String, List<String>> contacts;

    public PhoneBook() {
        contacts = new HashMap<>();
    }

    public void add(String surname, String phoneNumber) {
        contacts.computeIfAbsent(surname, k -> new ArrayList<>()).add(phoneNumber);
    }

    public List<String> get(String surname) {
        return contacts.getOrDefault(surname, Collections.emptyList());
    }

    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();
        book.add("Иванов", "50-45-96");
        book.add("Петров", "98-65-04");
        book.add("Иванов", "55-00-55");

        System.out.println("Телефоны Иванова: " + book.get("Иванов"));
        System.out.println("Телефоны Петрова: " + book.get("Петров"));
        System.out.println("Телефоны Сидорова: " + book.get("Сидоров"));
    }
}

