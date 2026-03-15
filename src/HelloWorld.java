import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(name = "HelloWorld", urlPatterns = "/HelloWorld")
public class HelloWorld extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置响应内容类型和编码，防止中文乱码
        response.setContentType("text/html;charset=UTF-8");

        // 获取输出流
        PrintWriter out = response.getWriter();

        // 输出 HTML 页面
        out.println("<!DOCTYPE html>");
        out.println("<html lang='zh-CN'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <title>Hello World</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <h1 style='color: green;'>🎉 Hello, World! 🎉</h1>");
        out.println("    <p>恭喜你成功运行第一个 Servlet！</p>");
        out.println("    <p>当前时间: " + new java.util.Date() + "</p>");
        out.println("</body>");
        out.println("</html>");

        // 刷新并关闭流（可选，容器会自动处理）
        out.flush();
        out.close();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}