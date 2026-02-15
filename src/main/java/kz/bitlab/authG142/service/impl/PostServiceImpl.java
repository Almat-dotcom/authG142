package kz.bitlab.authG142.service.impl;

import kz.bitlab.authG142.model.Post;
import kz.bitlab.authG142.repository.PostRepository;
import kz.bitlab.authG142.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;

    @Override
    public List<Post> getAllServices() {
        return postRepository.findAll();
    }

    @Override
    public Post addPost(String name, String content) {
        Post post = new Post();
        post.setName(name);
        post.setContent(content);

        return postRepository.save(post);
    }
}
