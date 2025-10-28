class Library {
    String bookName;
    static long totalbooks=5;

    Library(String bookName){
        this.bookName=bookName;
    }
    void bookIssue(){
        if(totalbooks>0){
            totalbooks--;
            System.out.println("book is successful issued ");
            System.out.println("book name : " + bookName);
            System.out.println("book left in library : "+ totalbooks);
        }else{
            System.out.println("sorry ! book not available in the labrary");
        }
    }

    void returnBook(){
        totalbooks++;
        System.out.println("returned successfuly");
        System.out.println("book left in the library " + totalbooks);
    }

    void addBooks(String who){
        if(who.equals("admin")){
            totalbooks++;
        System.out.println(" book add in the library " );
        System.out.println("total book available in the library  : "+  totalbooks);
        }
    }
    public static void main(String[] args) {
        Library book1=new Library("The journey of Ankit Kumar ");
        book1.bookIssue();
        book1.addBooks("admin");
        book1.returnBook();
    }
}