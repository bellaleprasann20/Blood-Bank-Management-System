


import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class DrugsServlet  extends HttpServlet{
	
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
		   
		   String Text5=req.getParameter("text5");
		   System.out.println(Text5);
		 
		   String Text6=req.getParameter("text6");
		   System.out.println(Text6);
		   
		   
		   
		  
		   LoginData Ld=new LoginData();
		   int b=Ld.isertData3(Text1,Text2,Text3,Text4,Text5, Text6);
		  
		   if(b>0){
			   pw.println("Drugs Details is Done Successfully");
			   pw.println("<html>");
			   pw.println("<body bgcolor='pink'>");
			  
			   pw.println("<a href='Admin.html'>BACK</a>");
			  
			   pw.println("</body>");
			   pw.println("</html>");
			   
		   }else{
			   pw.println("Not inserted successfully");
		   }
		   }catch(Exception e){
			   
		   }
	
	}

}


