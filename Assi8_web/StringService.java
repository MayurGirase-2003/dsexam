import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService
public class StringService {
	@WebMethod
	public String reverse(String s){
		return new StringBuilder(s).reverse().toString();
	}
	
	@WebMethod
	public String upper (String s){
		return s.toUpperCase();
	}
}
