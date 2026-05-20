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



}
