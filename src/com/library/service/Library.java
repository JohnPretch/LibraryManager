
package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;

import java.util.ArrayList;

public class Library {

    private ArrayList<LibraryItem> items;

    public Library() {
        items = new ArrayList<>();
    }

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        items.add(item);
    }

    public ArrayList<LibraryItem> getAllItems() {
        return new ArrayList<>(items);
    }

    public void removeItem(int id) {
        items.removeIf(item -> item.getId() == id);
    }

    public LibraryItem findItem(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public void updateItem(LibraryItem updatedItem) {
        if (updatedItem == null) {
            throw new IllegalArgumentException("Updated item cannot be null.");
        }

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == updatedItem.getId()) {
                items.set(i, updatedItem);
                return;
            }
        }
    }

    public ArrayList<LibraryItem> searchItems(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        keyword = keyword.toLowerCase().trim();

        for (LibraryItem item : items) {
            boolean matches = item.getTitle()
                    .toLowerCase()
                    .contains(keyword);

            if (item instanceof Book) {
                Book book = (Book) item;

                if (book.getAuthor().toLowerCase().contains(keyword)) {
                    matches = true;
                }
            }

            if (matches) {
                results.add(item);
            }
        }

        return results;
    }
}