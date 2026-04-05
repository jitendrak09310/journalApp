package net.engineeringdigest.journalApp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import net.engineeringdigest.journalApp.POJO.WeatherResponse;
@Component
public class WeatherService {

	@Value("${weather.api.key}")
	private String apiKey;

	private static final String uri = "http://api.weatherstack.com/current\r\n" + "    ? access_key = apiKey\r\n"
			+ "    & query = City";

	@Autowired
	private RestTemplate restTemplate;

	public WeatherResponse getWheather(String city) {
		String finalUri = uri.replace("City", city).replace("access_key", apiKey);
		ResponseEntity<WeatherResponse> exchange = restTemplate.exchange(finalUri, HttpMethod.GET, null,
				WeatherResponse.class);
		WeatherResponse body = exchange.getBody();
		return body;

	}

}
