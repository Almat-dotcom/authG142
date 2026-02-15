package kz.bitlab.authG142.service;

import kz.bitlab.authG142.model.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllServices();
    Post addPost(String name, String content);
}
