import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/product-info")
public class ProductInfo extends HttpServlet {
    @Override
    public void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Product Form</title></head><body>");
        out.print("<form action='product-display'>");
        out.println("<h2>Product Form</h2>");
        out.println("<form method='post' action='process'>");
        out.println("P_Name: <input type='text' name='name' required><br></br>");
        out.println("P_ID: <input type='number' name='id' required><br></br>");
        out.println("P_Price: <input type='number' name='price' required><br></br>");
        out.println("P_Quantity: <input type='number' name='quantity' required><br></br>");
        out.println("<input type='submit' value='Submit Feedback'>");
        out.println("</form>");
        out.println("</body></html>");
    }
}