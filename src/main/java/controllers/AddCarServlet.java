package controllers;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Car;
import repository.CarRepository;

import java.io.IOException;


@WebServlet("/add")
public class AddCarServlet extends HttpServlet {

    private CarRepository carRepository = new CarRepository();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("contextPath", request.getContextPath());

        request.getRequestDispatcher("/car-form.ftlh")
                .forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            String brand = request.getParameter("brand");
            String model = request.getParameter("model");
            Integer year = Integer.parseInt(request.getParameter("year"));
            String color = request.getParameter("color");
            Double price = Double.parseDouble(request.getParameter("price"));

            Car car = new Car();
            car.setBrand(brand);
            car.setModel(model);
            car.setYear(year);
            car.setColor(color);
            car.setPrice(price);

            carRepository.save(car);
            response.sendRedirect(request.getContextPath() + "/show");

        } catch (Exception e) {
            request.setAttribute("error", "Ошибка при добавлении автомобиля: " + e.getMessage());

            request.setAttribute("contextPath", request.getContextPath());


            request.getRequestDispatcher("/car-form.ftlh")
                    .forward(request, response);
        }
    }
}
