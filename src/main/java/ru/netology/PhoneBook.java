package ru.netology;

//public class PhoneBook {

import java.util.HashMap;
import java.util.Map;

//Создать пустой метод-заглушку add в классе PhoneBook, который только возвращает 0.
//    public int  add(String name, String number){
//        return 0;
//
//    }
    public class PhoneBook {
        private Map<String, String> contacts = new HashMap<>();

        public int add(String name, String phoneNumber) {
            // Если имени нет - добавляем, если есть - ничего не делаем
            if (!contacts.containsKey(name)) {
                contacts.put(name, phoneNumber);
            }
            // Возвращаем количество контактов (размер мапы)
            return contacts.size();
        }

        //Создать пустой метод-заглушку findByNumber в классе PhoneBook, который только возвращает null.
    //findByNumber — найти имя по номеру без полного перебора;
        public String findByNumber(String number){
            return null;
        }

}

