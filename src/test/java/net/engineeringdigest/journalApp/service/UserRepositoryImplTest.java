package net.engineeringdigest.journalApp.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import net.engineeringdigest.journalApp.Repository.UserRepositoryImpl;

@SpringBootTest
public class UserRepositoryImplTest {
	
	@Autowired
	private UserRepositoryImpl userRepo;
	@Test
	public void testSaveUserNew(){
		userRepo.getUserForSA();
	}
	
	
	

}
