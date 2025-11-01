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

@WebServlet("/showone")
public class ShowOneServlet extends HttpServlet {

    private CarRepository carRepository = new CarRepository();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");

        if (idParam != null && !idParam.trim().isEmpty()) {
            try {
                Long id = Long.parseLong(idParam);
                Car car = carRepository.findById(id);

                if (car != null) {
                    request.setAttribute("car", car);
                } else {
                    request.setAttribute("error", "Автомобиль не найден");
                }

            } catch (NumberFormatException e) {
                request.setAttribute("error", "Неверный идентификатор автомобиля");
            } catch (SQLException | ClassNotFoundException e) {
                request.setAttribute("error", "Ошибка при загрузке данных");
            }
        } else {
            request.setAttribute("error", "Не указан идентификатор автомобиля");
        }
        request.setAttribute("contextPath", request.getContextPath());
        request.getRequestDispatcher("/car-form.ftlh")
                .forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String brand = request.getParameter("brand");
            String model = request.getParameter("model");
            Integer year = Integer.parseInt(request.getParameter("year"));
            String color = request.getParameter("color");
            Double price = Double.parseDouble(request.getParameter("price"));

            Car car = new Car();
            car.setId(id);
            car.setBrand(brand);
            car.setModel(model);
            car.setYear(year);
            car.setColor(color);
            car.setPrice(price);

            carRepository.update(car);

            response.sendRedirect(request.getContextPath() + "/show");

        } catch (Exception e) {
            request.setAttribute("error", "Ошибка при обновлении данных");

            request.setAttribute("contextPath", request.getContextPath());

            request.getRequestDispatcher("/car-form.ftlh")
                    .forward(request, response);
        }
    }
}
