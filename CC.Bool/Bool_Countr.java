package CC.Bool;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.$.Q$Q.Int$Bool;
import CC.$.$Q.Bool_SOrc;

public class Bool_Countr
	implements BLoopr
{
//	public static final Clas_Rap Class=Init_StRt(Bool_Count.class,
//		Clas_Rap.class
//	);/*Dep ?done*/

	public Int$Bool Eval;
	@Override
	public boolean $Bool(Bool_SOrc SOrc)
	{
		int Num=0;
		while(SOrc.Has_Bool())
		{
			if(SOrc.$Bool())
			{Num+=1;}
		}

		return Eval.Int$Bool(Num);
	}

	public Bool_Countr(Int$Bool Eval)
	{this.Eval=Eval;}
	public Bool_Countr()
	{}

//	static{Init_Nd(Bool_Count.class);}
}