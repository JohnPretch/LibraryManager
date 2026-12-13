
package com.library.model;

public class Book extends LibraryItem implements Borrowable {

    private String author;
    private String genre;
    private boolean borrowed;
    private String borrowerName;

    public Book(int id, String title, int year, String author, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.borrowerName = "";
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty.");
        }
        this.genre = genre;
    }

    @Override
    public void borrow(String borrowerName) {
        if (borrowerName == null || borrowerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }

        if (borrowed) {
            throw new IllegalStateException("This book is already borrowed.");
        }

        this.borrowerName = borrowerName;
        this.borrowed = true;
    }

    @Override
    public void returnItem() {
        if (!borrowed) {
            throw new IllegalStateException("This book is not borrowed.");
        }

        this.borrowerName = "";
        this.borrowed = false;
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    @Override
    public String getDetails() {
        return getTitle() + " by " + author + " (" + getYear() + ")";
    }

    @Override
    public String toString() {
        return getDetails();
    }
}