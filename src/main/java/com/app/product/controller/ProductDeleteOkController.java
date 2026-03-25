package com.app.product.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.Action;
import com.app.Result;
import com.app.dao.ProductDAO;

public class ProductDeleteOkController implements Action {

	@Override
	public Result excute(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		Result result = new Result();
		ProductDAO productDAO = new ProductDAO();
		
		
		Long id = Long.parseLong(req.getParameter("id"));
		productDAO.delete(id);
		
//		어디로, 어떻게
		result.setPath("/mvc/list.product");
		result.setRedirect(true);
		
		return result;
	}

}
