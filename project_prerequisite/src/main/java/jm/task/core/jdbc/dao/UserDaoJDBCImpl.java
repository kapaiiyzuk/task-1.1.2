package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {

    public UserDaoJDBCImpl() {}

    private static final String CREATE_SQL = """
        CREATE TABLE IF NOT EXISTS users (
            id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(45),
            lastName VARCHAR(45),
            age TINYINT
        ) ENGINE=InnoDB;
        """;

    private static final String DROP_SQL = "DROP TABLE IF EXISTS users;";
    private static final String CLEAN_SQL = "TRUNCATE TABLE users;";
    private static final String INSERT_SQL =
            "INSERT INTO users (name, lastName, age) VALUES (?, ?, ?);";
    private static final String DELETE_BY_ID_SQL =
            "DELETE FROM users WHERE id = ?;";
    private static final String SELECT_ALL_SQL =
            "SELECT id, name, lastName, age FROM users;";

    @Override
    public void createUsersTable() {
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement()) {
            st.execute(CREATE_SQL);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при создании таблицы users", e);
        }
    }

    @Override
    public void dropUsersTable() {
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement()) {
            st.execute(DROP_SQL);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении таблицы users", e);
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        try (Connection conn = Util.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, name);
            ps.setString(2, lastName);
            ps.setByte(3, age);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении пользователя", e);
        }
    }

    @Override
    public void removeUserById(long id) {
        try (Connection conn = Util.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_BY_ID_SQL)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении пользователя по id=" + id, e);
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> result = new ArrayList<>();
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_SQL)) {

            while (rs.next()) {
                Long id = rs.getLong("id");
                String name = rs.getString("name");
                String lastName = rs.getString("lastName");
                Byte age = rs.getByte("age");
                result.add(new User(id, name, lastName, age));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех пользователей", e);
        }
        return result;
    }

    @Override
    public void cleanUsersTable() {
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement()) {
            st.execute(CLEAN_SQL);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при очистке таблицы users", e);
        }
    }
}
