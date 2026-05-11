public class TestClient{
	public static void main(String[] args){
	
	StringService service = new StringService();
	
	System.out.println("Reverse: " + service.reverse("hello"));
	System.out.println("Upper: " + service.upper("hello"));
	}
}
