package CC.Bool;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

public interface BLoopr_Havr
{
	/*
	Clas_Rap Class=Init_StRt(BLoopr_Havr_Abs.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	BLoopr Get_BLoopr();

	class BLoopr_Havr_ConcrEt implements BLoopr_Havr
	{
		/*
		public static final Clas_Rap Class=Init_StRt(BLoopr_Havr.class,
			Clas_Rap.class);
		/*Dep ?done*/

		private BLoopr BLoopr;
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public final BLoopr Get_BLoopr()
			{return BLoopr;}

		public BLoopr_Havr_ConcrEt(BLoopr BLoopr)
		{this.BLoopr=BLoopr;}
		public BLoopr_Havr_ConcrEt()
		{}

//		static{Init_Nd(BLoopr_Havr_Abs.class);}
	}
}