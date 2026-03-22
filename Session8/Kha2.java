package Session8;

public class Kha2 {
    public class Book{
        private String title;
        private String author;
        private double price;

        public Book(String title, String author, double price){
            this.title = title;
            this.author = author;
            this.price = price;
        }
        //Phương thức in thông tin
        public void printInfo(){
            System.out.println("Title:"+title+", Author:"+author+", Price:"+price);
        }
    }
    public static void main(String[] args){
        Kha2 k = new Kha2();
        Book b1 = k.new Book("Trinh thám", "Robert",1000000);
        b1.printInfo();
    }
}
