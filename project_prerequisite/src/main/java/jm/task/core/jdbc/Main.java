package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserServiceImpl();

        service.createUsersTable();

        service.saveUser("Alice", "Johnson", (byte) 22);
        System.out.println("Пользователь с именем – Alice добавлен в базу данных");
        service.saveUser("Bob", "Smith", (byte) 30);
        System.out.println("Пользователь с именем – Bob добавлен в базу данных");
        service.saveUser("Carol", "Brown", (byte) 28);
        System.out.println("Пользователь с именем – Carol добавлен в базу данных");
        service.saveUser("Dave", "Lee", (byte) 19);
        System.out.println("Пользователь с именем – Dave добавлен в базу данных");

        List<User> users = service.getAllUsers();
        users.forEach(System.out::println);

        service.cleanUsersTable();
        service.dropUsersTable();
    }
}
