package com.Library.library.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.*;

import jakarta.persistence.*;
@Entity
@Table(name = "books")

public class Book {



        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int book_id;

        private String title;
        private String author;
        private String category;
        private int totalCopies;
        private int availableCopies ;

        // Constructors
        public Book() {}

        public Book(String title, String author, String category, int total_copies, int available_copies) {
            this.title = title;
            this.author = author;
            this.category = category;
            this.totalCopies = totalCopies;
            this.availableCopies  =availableCopies ;
        }


        // Getters and setters
        public int getBook_id() {
            return book_id;
        }

        public void setBook_id(int book_id) {
            this.book_id = book_id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

        public void setAvailable_copies(int available_copies) {
            this.availableCopies  = availableCopies ;
        }



}
