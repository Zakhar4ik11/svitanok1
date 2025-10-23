package com.example.demo.controlles;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demo.models.Post;
import com.example.demo.repo.PostRepository;


@Controller
public class GreetingController {

    @Autowired
    private PostRepository postRepository;

    @GetMapping("/")
    public String home(Model model) {
        Iterable<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        return "home-main";
    }

    // Показывает форму добавления
    @GetMapping("/add")
    public String blogAdd(Model model) {
        return "blog-add";
    }

    // Обрабатывает POST-запрос при отправке формы
    @PostMapping("/add")
    public String blogPostAdd(Post post, Model model) {
        postRepository.save(post);
        return "redirect:/";  // После сохранения редирект на главную
    }


}