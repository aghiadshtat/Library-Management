package librarymanagement;

public class Book extends Item{
    private final String author;
    private final int pages;
    private final String publishingHouse;
    
    public Book(String name, int pages, String publishingHouse, String address, int yearOfPublication, String specialization) {
        super(address, yearOfPublication, specialization);
        this.author =name;
        this.pages = pages;
        this.publishingHouse = publishingHouse;
        

    }
//  لطباعة معلومات الكتاب
    @Override
    public void printInfo() {
        System.out.printf("""
                            Book's :
                            id: %d , address: %s
                            year of publication: %d , specialization: %s
                            author: %s , number of pages: %d
                            publishing House: %s
                            """,id,address,yearOfPublication,specialization,author,pages,publishingHouse);
        System.out.println("");
    } 
}

