package ma.xproce.video_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import ma.xproce.video_service.dao.entities.Creator;
import ma.xproce.video_service.dao.entities.Video;
import ma.xproce.video_service.dao.repositories.CreatorRepository;
import ma.xproce.video_service.dao.repositories.VideoRepository;
import java.util.List;
@SpringBootApplication
public class VideoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(VideoServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(CreatorRepository creatorRepository, VideoRepository videoRepository) {
		return args -> {
			List<Creator> creators = List.of(Creator.builder().name("Yassmine").email("yassmine@gmail.com").build(),
					Creator.builder().name("Sara").email("sara@gmail.com").build());
			creatorRepository.saveAll(creators);

			List<Video> videos = List.of(
					Video.builder().name("Java").description("Java is a programming language").url("http://java.com")
							.datePublication(new java.util.Date())
							.creator(creators.get(0)).build(),
					Video.builder().name("Spring Boot")
							.url("http://springboot.com")
							.description("Spring Boot is a framework for building web applications")
							.datePublication(new java.util.Date())
							.creator(creators.get(1)).build(),
					Video.builder().name("Spring Security")
							.url("http://springsecurity.com")
							.description("Spring Security is a framework for securing web applications")
							.datePublication(new java.util.Date())
							.creator(creators.get(1)).build());
			videoRepository.saveAll(videos);
		};
	}
							

}
