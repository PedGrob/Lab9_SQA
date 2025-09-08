package kku.sqa.lab.model;

// Class Declaration
public class Movie {

	// Fields / Attributes: คุณสมบัติหรือข้อมูลที่ Object จะต้องมี
	String title;
	String playlist;
	
	// Constructor: "โรงงาน" สำหรับสร้าง Object จากพิมพ์เขียวนี้
	public Movie(String title, String playlist) {
		this.title = title;
		this.playlist = playlist;
	}
	
	// Methods (Getters): วิธีการสำหรับดึงข้อมูลออกจาก Object
	public String getTitles() {
		return this.title;
	}
	
	public String getPlaylists() {
		return this.playlist;
	}
}