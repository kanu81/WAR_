package com.es.surfbi.servlets;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.DataAccessFactory;

/**
 * Servlet implementation class InitEnvServlet
 */
public class InitEnvServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(InitEnvServlet.class.getName());   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InitEnvServlet() {
        super();        
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {

		DataAccessFactory.instance().setServletContext(config.getServletContext());
		
		String contextPath = config.getServletContext().getRealPath("/WEB-INF");		
		log.info("ROAMAdmin App - ContextPath : " + contextPath);
		DataAccessFactory.instance().setContextPath(contextPath);
		
		// call initPropeties method
		DataAccessFactory.instance().initProperties();
	}

}
