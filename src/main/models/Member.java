package main.models;

import java.util.ArrayList;

public class Member {
    private String id;
    private String name;
    private ArrayList<String> borrowedBooks;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getBorrowedBooks() {
        return borrowedBooks;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void addBorrowedBook(String bookId) {
        borrowedBooks.add(bookId);
    }

    public void removeBorrowedBook(String bookId) {
        borrowedBooks.remove(bookId);
    }

    @Override
    public String toString() {
        return "Member{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", borrowedBooks=" + borrowedBooks +
                '}';
    }
}
