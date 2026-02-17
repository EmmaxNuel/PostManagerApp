package com.postManager;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PostManagerTest {

    @Test
    void testCanSerialize(){
        Post post = new Post();
        post.setId(1);
        post.setPostId(1000);
        post.setEmail("ola@gmail.com");
        post.setBody("Hello World");
        post.setAuthor("ola");


        String json = PostManager.serialize(post);
        assertNotNull(json);
        String expected = """
                    {
                      "id" : 1,
                      "postId" : 1000,
                      "email" : "ola@gmail.com",
                      "body" : "Hello World",
                      "author" : "ola"
                    }""";
                assertEquals(
                        expected.replace("\r\n","\n"),
                        json.replace("\r\n","\n"));

    }

    @Test
    void testCanConvertJsonToFile(){
        Post post = new Post();
        post.setId(1);
        post.setPostId(1000);
        post.setAuthor("Emmax");
        post.setBody("Hello World");
        post.setEmail("ola@gmail.com");

        String json = PostManager.serialize(post);
        System.out.println(json);

        PostManager.convert(json);
        assertNotNull(json);

    }


    @Test
    void testCanSerializeAListOfPosts() {
        ArrayList<Post> posts = new ArrayList<Post>();
        ArrayList<String> jsons = new ArrayList<>();
        for (int count = 0; count < 4; count++) {
            Post post = new Post();
            post = new Post();
            post.setId(1);
            post.setPostId(1000);
            post.setEmail("ola@gmail.com");
            post.setAuthor("Emmax");
            post.setBody("Hello World");
            posts.add(post);

        }

        jsons = PostManager.serializeList(posts);
        assertNotNull(jsons);

        assertEquals(jsons.size(), 4);
    }
}
