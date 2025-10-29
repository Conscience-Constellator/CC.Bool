package CC.Bool;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import java.util.Map;
import java.util.HashMap;

public class Byt_ID
{
	/*
	public static final Clas_Rap Class=Init_StRt(Byt_ID.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public byte ID;
		public byte Get_ID(){return ID;}
		public void Set_ID(byte ID){this.ID=ID;}

	private Byt_ID(byte ID)
	{Set_ID(ID);}

	public static final Map<Byte,Byt_ID> Reg=new HashMap<>();
//		static{for(){Reg.put();}}

//	static{Init_Nd(Byt_ID.class);}
}