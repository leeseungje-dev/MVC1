package a.b.c.controller;

import java.io.IOException;

import a.b.c.model.PlusModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/plus")
public class PlusServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("a.b.c.model.PlusServlet.doPost()");
		PlusModel.plus(req);
		req.getRequestDispatcher("/WEB-INF/views/result.jsp").forward(req, resp);
	}
}
