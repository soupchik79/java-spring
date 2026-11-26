package org.example.lecturetask;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class LectureTaskController {
    @RequestMapping("/")
    public String helloWorld() {
        return "Hello World";
    }
}

