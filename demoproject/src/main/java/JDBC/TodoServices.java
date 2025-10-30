package JDBC;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// logics for specific process ....data can be fetched from the db
//server side

@Service //bean
public class TodoServices {

    @Autowired
    private Repostori repo;

    void getall(){
        System.out.println(repo.getAllTodo());
    }
}
