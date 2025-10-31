import java.util.ArrayList;
import java.util.HashMap;

public class PhoneBook{
        private HashMap<String, ArrayList<String>> contacts = new HashMap<>();

        public void add(String name, String phonenumber){
            if (contacts.containsKey(name)) {
                contacts.get(name).add(phonenumber);
            }
            else{
                ArrayList<String> numbers = new ArrayList<>();
                numbers.add(phonenumber);
                contacts.put(name,numbers);
            }
        }

        public void find (String name){
            if (contacts.containsKey(name)){
                System.out.println("Номер телефона " + name + ": " + contacts.get(name));
            }
            else{
                System.out.println("Контакт не найден");
            }
        }

        public void containsPhoneNumber(String phoneNumber){
            boolean found = false;

            for (ArrayList<String> numbers : contacts.values()) {
                if (numbers.contains(phoneNumber)) {
                    found = true;
                    break;
                }
            }
            if (found == true) {
                System.out.println("Данный номер есть в телефонной книге");
            } else {
                System.out.println("Неправильно введённый номер");
            }
        }
    }