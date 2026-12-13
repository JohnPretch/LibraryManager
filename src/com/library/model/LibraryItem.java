
package com.library.model;

import java.time.Year;

public abstract class LibraryItem {

    private int id;
    private String title;
    private int year;

    public LibraryItem(int id, String title, int year) {
        setId(id);
        setTitle(title);
        setYear(year);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }
        this.id = id;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title;
    }

    public void setYear(int year) {
        if (year < 1450 || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid publication year.");
        }
        this.year = year;
    }

    public abstract String getDetails();

    @Override
    public abstract String toString();
}
