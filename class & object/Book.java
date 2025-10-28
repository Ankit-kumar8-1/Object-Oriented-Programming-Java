
class Book{
    static int totalNoOfBooks;
    String author;
    String title;
    String isbn;
    boolean isBorrowed;

    static {
        totalNoOfBooks=0;
    }
    {
        totalNoOfBooks++;
    }
    
    Book(String author,String title,String isbn){
        this.author=author;
        this.title=title;
        this.isbn=isbn;
    }
    Book(String isbn){
        this(isbn,"unkonwn","Unknown");
    }

    static int getTotalNoOfBooks(){
        return totalNoOfBooks;
    }


    void borrowBook(){
        if(isBorrowed){
            System.out.println("Book is already borrower");
        }else{
        this.isBorrowed=true;
        System.out.println("enjoy "+ this.title );
    }
    }
    
    void returnBook(){
        if(isBorrowed){
            this.isBorrowed=false;
            System.out.println(" hope you enjoy , please leave a review ");
        }else{
            System.out.println("this book is already in the library ");
        }
    }

    public static void main(String[] args) {
        Book designOfThink=new Book("author","story of ankit ","1");
        Book myBook=new Book("1");
        System.out.println(Book.getTotalNoOfBooks());
        designOfThink.borrowBook();
        myBook.borrowBook();
        designOfThink.borrowBook();
        designOfThink.returnBook();
        designOfThink.returnBook();
    }
}
    