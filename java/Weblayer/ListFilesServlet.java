package Weblayer;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ListFilesServlet")
public class ListFilesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String comp = request.getParameter("comp"); // drill, swimming etc
        String folderPath = getServletContext().getRealPath("/competitions/" + comp);

        File folder = new File(folderPath);
        List<String> files = new ArrayList<>();

        if (folder.exists() && folder.isDirectory()) {
            for (File f : folder.listFiles()) {
                files.add("competitions/" + comp + "/" + f.getName());
            }
        }

        // Manual JSON உருவாக்கு
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < files.size(); i++) {
            json.append("\"").append(files.get(i).replace("\\", "/")).append("\"");
            if (i < files.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");

        response.setContentType("application/json");
        response.getWriter().write(json.toString());
    }
}
