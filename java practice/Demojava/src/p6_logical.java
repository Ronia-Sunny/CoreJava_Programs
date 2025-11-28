
public class p6_logical {

	public static void main(String[] args) 
	{
		System.out.println(" 10 > 0 and 10 < 100 " 
				+ ((10 > 0) && (10 < 100)));
		System.out.println(" 10 > 100 and 10 < 100 "
				 + ((10 > 0) || (10 < 100)));
		System.out.println(" !(10 > 100) " + (!(10 > 100)));
	}

}
