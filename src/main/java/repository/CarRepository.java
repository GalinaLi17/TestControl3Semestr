package repository;

import model.Car;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarRepository {
    public List<Car> findAll() throws SQLException, ClassNotFoundException {

        List<Car> cars = new ArrayList<>();
        Connection connection = DbConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(
                "SELECT * FROM cars ORDER BY id"
        );

        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            Car car = new Car();
            car.setId(resultSet.getLong("id"));
            car.setBrand(resultSet.getString("brand"));
            car.setModel(resultSet.getString("model"));
            car.setYear(resultSet.getInt("year"));
            car.setColor(resultSet.getString("color"));
            car.setPrice(resultSet.getDouble("price"));

            cars.add(car);
        }

        resultSet.close();
        statement.close();
        connection.close();

        return cars;
    }

    public Car findById(Long id) throws SQLException, ClassNotFoundException {

        Connection connection = DbConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(
                "SELECT * FROM cars WHERE id = ?"
        );
        statement.setLong(1, id);

        ResultSet resultSet = statement.executeQuery();

        Car car = null;
        if (resultSet.next()) {
            car = new Car();
            car.setId(resultSet.getLong("id"));
            car.setBrand(resultSet.getString("brand"));
            car.setModel(resultSet.getString("model"));
            car.setYear(resultSet.getInt("year"));
            car.setColor(resultSet.getString("color"));
            car.setPrice(resultSet.getDouble("price"));
        }

        resultSet.close();
        statement.close();
        connection.close();

        return car;
    }

    public void save(Car car) throws SQLException, ClassNotFoundException {
        Connection connection = DbConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO cars (brand, model, year, color, price) VALUES (?, ?, ?, ?, ?)"
        );

        statement.setString(1, car.getBrand());
        statement.setString(2, car.getModel());
        statement.setInt(3, car.getYear());
        statement.setString(4, car.getColor());
        statement.setDouble(5, car.getPrice());

        int affectedRows = statement.executeUpdate();

        statement.close();
        connection.close();
    }

    public void update(Car car) throws SQLException, ClassNotFoundException {
        Connection connection = DbConnection.getConnection();

        PreparedStatement statement = connection.prepareStatement(
                "UPDATE cars SET brand = ?, model = ?, year = ?, color = ?, price = ? WHERE id = ?"
        );

        statement.setString(1, car.getBrand());
        statement.setString(2, car.getModel());
        statement.setInt(3, car.getYear());
        statement.setString(4, car.getColor());
        statement.setDouble(5, car.getPrice());
        statement.setLong(6, car.getId());

        int affectedRows = statement.executeUpdate();
        statement.close();
        connection.close();
    }
}