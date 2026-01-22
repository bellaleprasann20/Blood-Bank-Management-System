import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class LoginServlet extends HttpServlet {

	
	   public void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException{
		   
		   
		   System.out.println("Hai");
		   res.setContentType("text/html");
		   try{
		   PrintWriter pw=res.getWriter();
		   
		   String enmae=req.getParameter("text1");
		   System.out.println(enmae);
		   String epass=req.getParameter("text2");
		   System.out.println(epass);
		   LoginData Ld=new LoginData();
		   boolean b=Ld.getData(enmae, epass);
		   if(b){
			   pw.println("Succcess ful login user id is"+enmae+"<a href='homepage.html'>HOME </a>");
		   }else{
			   pw.println("Not Welcome");
		   }
		   }catch(Exception e){
			   
		   
		   }
	   }
}
