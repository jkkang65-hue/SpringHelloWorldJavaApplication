import org.springframework.beans.factory.annotation.Autowired;


public class HelloWorld {
	String msg;

	public void setMsg(String msg) {
		this.msg = msg;
	}	
	
	public void getMsg() {
		//return msg;
		System.out.println("Your Message : " + msg);
	}
}