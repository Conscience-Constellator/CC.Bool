package CC.Bool;

public abstract class Strechr
{
	public double Strech(double In)
	{return In/2;}
	public abstract boolean Dubl$Bool(double In);

	Strechr
		Or=new Strechr()
		{
			@Override
			public boolean Dubl$Bool(double In)
			{return In!=0;}
		},
		Al=new Strechr()
		{
			@Override
			public boolean Dubl$Bool(double In)
			{return In>=0;}
		};
}