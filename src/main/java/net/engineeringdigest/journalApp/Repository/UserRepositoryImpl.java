package net.engineeringdigest.journalApp.Repository;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import net.engineeringdigest.journalApp.Model.Users;

@Component
public class UserRepositoryImpl {

	@Autowired
	private MongoTemplate mongoTemplate;

	public List<Users> getUserForSA() {

		Query query = new Query();

		query.addCriteria(Criteria.where("userName").is("Jitendra"));
		query.addCriteria(Criteria.where("email").exists(true));
		query.addCriteria(Criteria.where("sentimentAnalysis").is(true));
		List<Users> users = mongoTemplate.find(query, Users.class);

		return users;
	}

}
