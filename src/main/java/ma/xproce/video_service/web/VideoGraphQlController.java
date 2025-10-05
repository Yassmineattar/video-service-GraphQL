package ma.xproce.video_service.web;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import ma.xproce.video_service.dao.entities.Creator;
import ma.xproce.video_service.dao.entities.Video;
import ma.xproce.video_service.dao.repositories.CreatorRepository;
import ma.xproce.video_service.dao.repositories.VideoRepository;

@Controller
public class VideoGraphQlController {

    private final CreatorRepository creatorRepository;
    private final VideoRepository videoRepository;

    VideoGraphQlController(CreatorRepository creatorRepository, VideoRepository videoRepository) {
        this.creatorRepository = creatorRepository;
        this.videoRepository = videoRepository;
    }
    @QueryMapping
    public List<Video> videoList(){
        return videoRepository.findAll();
    }

    @QueryMapping
    public Creator creatorById(@Argument("id") Long id){
        return creatorRepository.findById(id).orElseThrow(()->new RuntimeException(String.format("Creator %s not found", id)));
    }
}
