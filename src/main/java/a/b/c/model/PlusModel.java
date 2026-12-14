package a.b.c.model;

import jakarta.servlet.http.HttpServletRequest;

public class PlusModel {
	// 객체를 여러개 만들 필요 없으므로 static or singleton
	public static void plus(HttpServletRequest req) {
		System.out.println("a.b.c.model.PlusModel.plus()");
		int number1 = Integer.valueOf(req.getParameter("number1"));
		int number2 = Integer.valueOf(req.getParameter("number2"));
		int number3 = Integer.valueOf(req.getParameter("number3"));
		int sum = number1 + number2 + number3;
		
		// 리턴이 아니고 req 로 받는 이유?
		req.setAttribute("sum", sum);
	}
}
