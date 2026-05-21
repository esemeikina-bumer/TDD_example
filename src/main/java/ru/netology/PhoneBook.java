package ru.netology;

//public class PhoneBook {

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

//Создать пустой метод-заглушку add в классе PhoneBook, который только возвращает 0.
//    public int  add(String name, String number){
//        return 0;
//
//    }
    public class PhoneBook {
    private Map<String, String> nameToNumber = new HashMap<>();
    private Map<String, String> numberToName = new HashMap<>();
    private Set<String> sortedNames = new TreeSet<>();


    public int add(String name, String phoneNumber) {
        // Если имени нет - добавляем, если есть - ничего не делаем
        if (!nameToNumber.containsKey(name)) {
            nameToNumber.put(name, phoneNumber);
            numberToName.put(phoneNumber,name);
            sortedNames.add(name);
        }
        // Возвращаем количество контактов (размер мапы)
        return nameToNumber.size();
    }

    //Создать пустой метод-заглушку findByNumber в классе PhoneBook, который только возвращает null.
    //findByNumber — найти имя по номеру без полного перебора;
//        public String findByNumber(String number){
//            return null;
//        }
    //Реализовать метод findByNumber так, чтобы все тесты проходили.

    public String findByNumber(String number) {
        // Если номера нет в книге - возвращаем null
        //пришлось добавить мапу
        return numberToName.get(number);
    }

    //Создать пустой метод-заглушку findByName в классе PhoneBook, который только возвращает null.
    public String findByName(String name){
        //return null;
        return  nameToNumber.get(name);
    }


    // Временная заглушка - ничего не выводит
    public void printAllNames() {
        // заглушка: пустой метод
        // TODO: реализовать вывод имен в алфавитном порядке
    }

//    public void printAllNames() {
//        for (String name : sortedNames) {
//            System.out.println(name);
//        }
//    }

}


