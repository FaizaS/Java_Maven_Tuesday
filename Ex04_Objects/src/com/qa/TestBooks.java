package com.qa;

public class TestBooks {

    public static void main(String[] args) {

        Book book1 = new Book("Harry Potter and the Chamber of Secrets", "JK Rowling", 20);
        Book book2 = new Book("Harry Potter and Prisoner of Azkaban", "JK Rowling", 18);
        Book book3 = new Book("Harry Potter and the Goblet of Fire", "JK Rowling", 17);

        Book[] bookArray = new Book[3];

        bookArray[0] = book1;
        bookArray[1] = book2;
        bookArray[2] = book3;

        System.out.println(book1.toString());

        System.out.println("The best Harry Potter Book is: " + book3.getTitle());

        for (int x = 0; x < bookArray.length; x++){
            System.out.println(bookArray[x]);
        }


    }
}
