package kku.sqa.lab.service;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import kku.sqa.lab.api.MovieService;
import kku.sqa.lab.data.stub.MovieServiceStub;
import kku.sqa.lab.model.Movie;

class FavoriteMovieTest {

	@Test
	void TestFavoriteMoviewithStub() {

		// Arrange: ส่วนของการจัดเตรียมข้อมูลและ Object ที่จำเป็น
		MovieService movieService = new MovieServiceStub();
		FavoriteMovie favoriteMovie = new FavoriteMovie(movieService);
		
		// Act: ส่วนของการเรียกใช้งานเมธอดที่ต้องการทดสอบ
		List<Movie> movieList = favoriteMovie.getMovie("username", "horror");
		
		// Assert: ส่วนของการตรวจสอบผลลัพธ์
		assertEquals(5, movieList.size());
	}

}
