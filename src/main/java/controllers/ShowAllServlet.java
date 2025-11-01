package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Car;
import repository.CarRepository;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/show")
public class ShowAllServlet extends HttpServlet {

    private CarRepository carRepository = new CarRepository();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            List<Car> cars = carRepository.findAll();

            request.setAttribute("cars", cars);

        } catch (SQLException | ClassNotFoundException e) {
            request.setAttribute("error", "Ошибка при загрузке данных из БД");
        }
        request.setAttribute("contextPath", request.getContextPath());
        request.getRequestDispatcher("/show-all.ftlh")
                .forward(request, response);
    }
}