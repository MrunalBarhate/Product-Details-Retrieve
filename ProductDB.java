import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.*;

@WebServlet("/product-display")
public class ProductDB extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String p_name = req.getParameter("name");
        int p_id = Integer.parseInt(req.getParameter("id"));
        int p_price = Integer.parseInt(req.getParameter("price"));
        int p_quantity = Integer.parseInt(req.getParameter("quantity"));

        String oracleDriver = "oracle.jdbc.driver.OracleDriver";
        String oracleUrl = "jdbc:oracle:thin:@localhost:1521:xe";
        String userName = "system";
        String password = "mrunal@123";

        try {
            //Register Driver.
            Class.forName(oracleDriver);
            //Create connection";
            Connection con = DriverManager.getConnection(oracleUrl, userName, password);

            String  query = "insert into products values(?,?,?,?)";
            PreparedStatement stmt = con.prepareStatement(query);

            stmt.setString(1, p_name);
            stmt.setInt(2, p_id);
            stmt.setInt(3, p_price);
            stmt.setInt(4, p_quantity);

            int count = stmt.executeUpdate();

            System.out.println("Insertion Successful!!!");
            System.out.println(count + " : Rows Inserted");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Product Display</title></head>");
        out.print("<body>");
        out.print("<form action='retrieve-products'>");
        out.print("Product Details Inserted Successfully!!!<br></br>");
        out.println("<input type='submit' value='View Details'>");
        out.print("</form>");
        out.print("</body>");
        out.print("</html>");

    }
}
