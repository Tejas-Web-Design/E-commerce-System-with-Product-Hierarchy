/**
 * 
 */
package com.ecommerce.products;

/**
 * 
 */


public class BookProduct extends Product {

    private String author;
    private String isbn;
    private String publisher;
    private int numberOfPages;

    // Constructor
    public BookProduct(String id,
                       String name,
                       double price,
                       String description,
                       int stockQuantity,
                       String author,
                       String isbn,
                       String publisher,
                       int numberOfPages) {

        super(id, name, price, description, stockQuantity);

        this.author = author;
        this.isbn = isbn;
        this.publisher = publisher;
        this.numberOfPages = numberOfPages;
    }

    // Discount Calculation
    @Override
    public double calculateDiscount() {
        return price * 0.05; // 5% Discount
    }

    // Display Product Details
    @Override
    public void displayInfo() {

        System.out.println("\n========== 📚 BOOK PRODUCT ==========");

        super.displayInfo();

        System.out.println("Category        : Book");
        System.out.println("Author          : " + author);
        System.out.println("ISBN            : " + isbn);
        System.out.println("Publisher       : " + publisher);
        System.out.println("Pages           : " + numberOfPages);

        System.out.println("==================================");
    }

    // Getters

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    // Setters

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}