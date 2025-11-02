package com.in28min.springboot.myfirstwebapp.hello;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@SessionAttributes("name")
public class SayHelloController {
	
	@Autowired
    private AuthenticationController authentication;  

	//private Logger logger=LoggerFactory.getLogger(getClass());
    @RequestMapping("/say-hello")
    @ResponseBody
    public String sayHello() {
        return "Hello what will you learn today?";
    }

   @RequestMapping(value="/",method=RequestMethod.GET)
   public String gotowelcome(ModelMap model)
   {
	   model.put("name",getLoggedinUsername());
	   return "welcome";
   }
   
   private String getLoggedinUsername()
   {
	   Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
	   return authentication.getName();
   }

	/*@RequestMapping("/say-hello-html")
    @ResponseBody
    public String sayHelloHtml() {
        StringBuffer sb = new StringBuffer();
        sb.append("<html>");
        sb.append("<head><title>My first html page</title></head>");
        sb.append("<body>");
        sb.append("Hello world using HTML");
        sb.append("</body>");
        sb.append("</html>");
        return sb.toString();
    }
    */
    @RequestMapping(value="sayHello",method=RequestMethod.GET)
  
    public String sayHelloJsp() {
    	
        return "sayHello";
    }
    
    
    
    

    @RequestMapping(value="sayHello", method=RequestMethod.POST)
    public String gotowelcome(@RequestParam String name, 
                              @RequestParam String password, 
                              ModelMap model) {

        boolean isAuthenticated = authentication.authenticate(name, password);
        model.put("name", name);
        model.put("password", password);

        if (isAuthenticated) {
            return "welcome";
        } else {
            model.put("error", "Invalid credentials!");
            return "sayHello";
        }
    }
    
    
}
