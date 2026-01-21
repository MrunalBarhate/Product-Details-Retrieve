import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@WebServlet("/retrieve-products")
public class ProductRetrieve extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String oracleDriver = "oracle.jdbc.driver.OracleDriver";
        String oracleUrl = "jdbc:oracle:thin:@localhost:1521:xe";
        String userName = "system";
        String password = "mrunal@123";

        try {

            Class.forName(oracleDriver);

            Connection con = DriverManager.getConnection(
                    oracleUrl, userName, password);

            Statement stmt = con.createStatement();

            String query = "SELECT * FROM products";
            ResultSet rs = stmt.executeQuery(query);

            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>View Products</title></head><body>");

            out.println("<h2>All Product Details</h2>");

            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Product Name</th>");
            out.println("<th>Product ID</th>");
            out.println("<th>Product Price</th>");
            out.println("<th>Product Quantity</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString(1) + "</td>");
                out.println("<td>" + rs.getInt(2) + "</td>");
                out.println("<td>" + rs.getInt(3) + "</td>");
                out.println("<td>" + rs.getInt(4) + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</body></html>");


            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error occurred.</h3>");
        }
    }
}
