package ArraysTest;

public class Book {
	String author;
	int bookid; 
	String title;
	boolean isavailable;
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public int getbookid() {
		return bookid;
	}
	public void setbookid(int bookid) {
		this.bookid=bookid;
	}
	public String gettitle() {
		return title;
	}
	public void settitle(String title) {
		this.title=title;
	}
	public boolean getisavailable() {
		return isavailable;}
	public void setisavailable(boolean isavailable) {
		this.isavailable=isavailable;
	}

	public Book(int bookid, String author,String title,boolean isavailable) {
		this.bookid=bookid;
		this.author=author;
		this.title=title;
		this.isavailable=isavailable;
	}
	public void display() {
		System.out.println(bookid+" "+author+" "+title+" "+isavailable);
	}
	
}
