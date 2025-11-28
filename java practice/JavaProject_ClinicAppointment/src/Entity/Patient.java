package Entity;

public class Patient 
{
	private int pid;
	private String pname;
	private int page ;
	
	public Patient(int pid,String pname,int age)
	{
		this.pid=pid;
		this.pname =pname;
		this.page=age;		
	}
	
	public void getpid(final int pid)
	{
		this.pid=pid;
		
	}
	
	public void getpname(final String pname)
	{
		this.pname=pname;
	}
	
	public void getage(final int page)
	{
		this.page=page;
	}
	
	public int getpid()
	{
		return this.pid;
	}
	
	public String getpname()
	{
		return this.pname;
	}
	
	public int getpage()
	{
		return this.page;
	}
}














