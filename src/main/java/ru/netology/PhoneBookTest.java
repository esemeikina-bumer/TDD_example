package ru.netology;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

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

    @Test
    public void testPrintAllNamesInAlphabeticalOrder() {
        PhoneBook pb = new PhoneBook();
        pb.add("Мария", "456");
        pb.add("Анна", "111");
        pb.add("Иван", "123");

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        pb.printAllNames();

        // Нормализуем переносы строк
        String actual = outContent.toString().replace("\r\n", "\n");
        String expected = "Анна\nИван\nМария\n";

        assertEquals(expected, actual);
    }

}
