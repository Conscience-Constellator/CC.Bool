package CC.Bool;

import java.util.List;
import static java.util.Arrays.asList;

public interface BLoopr_W_List_Havr<Bool_ResOrc> extends BLoopr_Havr
{
//	Clas_Rap Class=Init_StRt(BLoopr_W_List_Havr_Abs.class,
//		Clas_Rap.class
//	);/*Dep ?done*/

	/**A list of objects, each 1 to be used for A boolean.*/
	List<Bool_ResOrc> List();

	class BLoopr_W_List_Havr_ConcrEt<Bool_RsOrc>
	extends BLoopr_Havr_ConcrEt
	implements BLoopr_W_List_Havr<Bool_RsOrc>
	{
//		public static final Clas_Rap Class=Init_StRt(BLoopr_W_List_Havr_Abs.class,
//			Clas_Rap.class
//		);/*Dep ?done*/

		public List<Bool_RsOrc> List;
			@Override
			public List<Bool_RsOrc> List()
			{return List;}

		public BLoopr_W_List_Havr_ConcrEt(BLoopr Loopr,List<Bool_RsOrc> List)
		{
			super(Loopr);
			this.List=List;
		}
		public BLoopr_W_List_Havr_ConcrEt(BLoopr Loopr,Bool_RsOrc... List)
		{this(Loopr,asList(List));}
		public BLoopr_W_List_Havr_ConcrEt()
		{}

//		static{Init_Nd(BLoopr_W_List_Havr_Abs.class);}
	}
}