package net.engineeringdigest.journalApp.schedular;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

import net.engineeringdigest.journalApp.Model.Journal;
import net.engineeringdigest.journalApp.Model.Users;
import net.engineeringdigest.journalApp.Repository.UserRepositoryImpl;
import net.engineeringdigest.journalApp.Services.EmailService;
import net.engineeringdigest.journalApp.Services.SentimentAnalysisService;
import net.engineeringdigest.journalApp.utilities.Constants;


public class UserSchedular {

	@Autowired
	private EmailService emailService;

	@Autowired
	private UserRepositoryImpl userRepository;

	@Autowired
	private SentimentAnalysisService sentimentAnalysisService;

	@Scheduled(cron = "0 0 9 ? * MON")
	public void fetchUserAndSendSaEmail() {

		List<Users> users = userRepository.getUserForSA();

		for (Users user : users) {

			List<Journal> journalEntries = user.getJournalEntries();
			List<String> filteredEntries = journalEntries.stream()
					.filter(s -> s.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS)))
					.map(x -> x.getContent()).collect(Collectors.toList());
			String entry = String.join(" ", filteredEntries);
			String sentiment = sentimentAnalysisService.getSentiment(entry);
			emailService.sendEmail(user.getEmail(), "Sentiment", "Jitendra", "Test", Constants.FILE_PATH);
		}

	}

}
