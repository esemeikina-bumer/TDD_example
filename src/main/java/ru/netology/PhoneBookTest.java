package ru.netology;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PhoneBookTest {
    @Test
    public void testAddReturnsZero() {
        PhoneBook phoneBook = new PhoneBook();
        int result = phoneBook.add("Тест", "123");
        assertEquals(1, result);
    }
    @Test
    public void testFindByNumberReturnsName(){
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иван", "123");
        String result = phoneBook.findByNumber("123");
        assertEquals("Иван",result);
    }

    @Test
    public void testFindByNameReturnsNumber(){
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иван", "123");
        String result = phoneBook.findByName("Иван");
        assertEquals("123",result);
    }

}
