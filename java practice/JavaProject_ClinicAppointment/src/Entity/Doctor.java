package Entity;

public class Doctor 
{
	private String id;
	private String spec;
	private String name;
	
	public Doctor(String id,String spec,String name)
	{
		this.id=id;
		this.spec=spec;
		this.name=name;
	}
	
	public void setId(final String id)
	{
		this.id=id;
	}
	
	public void setSpec(final String spec)
	{
		this.spec=spec;
	}
	
	public void setName(final String name)
	{
		this.name=name;
	}
	
	public String getId()
	{
		return this.id;
	}
	
	public String getSpec()
	{
		return this.spec;
	}
	
	public String getName()
	{
		return this.name;
	}
}
