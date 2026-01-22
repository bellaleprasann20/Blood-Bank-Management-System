


import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class RegisterServlet  extends HttpServlet{
	
	public void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException{
		 System.out.println("Hai");
		   res.setContentType("text/html");
		   try{
		   PrintWriter pw=res.getWriter();
		   
		   String Text1=req.getParameter("text1");
		   System.out.println(Text1);
		   String Text2=req.getParameter("text2");
		   System.out.println(Text2);
		   String Text3=req.getParameter("text3");
		   System.out.println(Text3);
		   String Text4=req.getParameter("text4");
		   System.out.println(Text4);
		
		   
		   
		   
		  
		   LoginData Ld=new LoginData();
		   int b=Ld.isertData2(Text1,Text2,Text3,Text4);
		  
		   if(b>0){
			   pw.println("Registeration is Done Successfully");
			   pw.println("<html>");
			   pw.println("<body bgcolor='pink'>");
			  
			   pw.println("<a href='login.html'>LOGIN</a>");
			  
			   pw.println("</body>");
			   pw.println("</html>");
			   
		   }else{
			   pw.println("Not inserted successfully");
		   }
		   }catch(Exception e){
			   
		   }
	
	}

}


