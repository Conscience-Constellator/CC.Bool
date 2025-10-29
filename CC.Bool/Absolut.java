package CC.Bool;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.$.$Q.Bool_SOrc;
import CC.Encycloped.Abs.Org.Comput.Bi.Absolut_CalculAtr;

public class Absolut implements BLoopr
{
	/*
	public static final Clas_Rap Class=Init_StRt(Short_Crcit.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public Absolut_CalculAtr CalculAtr;
	public boolean X,Countr;
		public boolean Get_Out(){return Countr;}
		public void Set_Out(boolean Out){this.Countr=Out;}
		public boolean Get_X(){return X;}
		public void Set_X(boolean X){this.X=X;}
		public void Set(boolean Out,boolean X)
		{
			Set_Out(Out);
			Set_X(X);
		}

	public boolean $Bool(Absolut_CalculAtr CalculAtr,Bool_SOrc SOrc)
	{return CalculAtr.CalculAt(SOrc,X,Countr);}
		@Override
		public boolean $Bool(Bool_SOrc SOrc)
		{return $Bool(CalculAtr,SOrc);}

	public Absolut(boolean Countr,boolean X)
	{
		this.Countr=Countr;
		this.X=X;
	}
	public Absolut()
	{}
		public static Absolut
			Al=new Absolut(false,false),
			NAl=new Absolut(false,true),
			Or=new Absolut(true,true),
			NOr=new Absolut(true,false);

	public static class Short_Crcit_Mutbl
		extends Absolut
	{
		public Short_Crcit_Mutbl(boolean Out,boolean Rly)
		{super(Out,Rly);}
		public Short_Crcit_Mutbl()
		{}
			public static Short_Crcit_Mutbl Al(){return new Short_Crcit_Mutbl(false,false);}
			public static Short_Crcit_Mutbl NAl(){return new Short_Crcit_Mutbl(false,true);}
			public static Short_Crcit_Mutbl Or(){return new Short_Crcit_Mutbl(true,true);}
			public static Short_Crcit_Mutbl NOr(){return new Short_Crcit_Mutbl(true,false);}

//		static{Init_Nd(Short_Crcit_Mutbl.class);}
	}
//	static{Init_Nd(Short_Crcit.class);}
}