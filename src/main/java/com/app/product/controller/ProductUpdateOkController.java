package com.app.product.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.Action;
import com.app.Result;
import com.app.dao.ProductDAO;
import com.app.vo.ProductVO;

public class ProductUpdateOkController implements Action {

	@Override
	public Result excute(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		Result result = new Result();
		
//		1. 화면에서 받는 값을 DB에서 반영하여 수정한다.
//		화면에서 받은 값을 가져오자
		ProductDAO productDAO = new ProductDAO();
		ProductVO productVO = new ProductVO();
		
		String id = req.getParameter("id");
		String productName = req.getParameter("productName");
		String ProductPrice = req.getParameter("productPrice");
		String ProductStock = req.getParameter("productStock");
		
//		DB에 반영하려면 DB에 접근하는 객체가 필요하다 -> ProductDAO 필요
//		update에 값을 한번에 담아서 보내자 -> ProductVO
		productVO.setId(Long.parseLong(id));
		productVO.setProductName(productName);
		productVO.setProductPrice(Integer.parseInt(ProductPrice));
		productVO.setProductStock(Integer.parseInt(ProductStock));
//		ProductVO에 화면에서 받은 값을 모두 담자!

		
		productDAO.update(productVO);
		
		
//		2. 어디로, 어떻게를 정의한다. -> Result
		result.setPath("/mvc/read.product?id=" + id);
		
		result.setRedirect(true); // redirect 필요시 true

		return result;
	}

}
