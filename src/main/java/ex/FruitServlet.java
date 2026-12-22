package ex;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/FruitServlet")
public class FruitServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request,
        HttpServletResponse response
    )
        throws ServletException, IOException {
      Fruit fruit = new Fruit("いちご", 700);
      HttpSession session = request.getSession();
      session.setAttribute("fruit", fruit);
      request.getRequestDispatcher("/WEB-INF/ex/fruit.jsp").forward(request, response);
      }
}
