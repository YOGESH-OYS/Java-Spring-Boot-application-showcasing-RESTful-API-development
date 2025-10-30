package JDBC;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/todo/profile")
public class TodoController {

    String name = "Yogesh";
    int age = 20;

    @Autowired
    private TodoServices todo;

    @GetMapping("/name/{name}")
    String Username(@PathVariable String name){
        todo.getall();
        return "hi the user name is "+name+" !!";
    }

    @GetMapping("/age/{age}")
    String Userage(@PathVariable int age){
        return "the user age is "+age+" !!";
    }

    @GetMapping("/id/{id}")
    String UserId(@PathVariable int id){
        return "user id "+id;
    }

    @GetMapping("/details/{id}")
    String UserDetails(@PathVariable int id){
        if(id == 1828){
            return "the name is "+name+" ,age is"+age;
        }
        return "not valid id";
    }
}
