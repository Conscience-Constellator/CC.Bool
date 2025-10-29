package CC.Bool;

import CC.$.$Q.Bool_SOrc;

import java.util.NoSuchElementException;

public class AltrnAt
{
	public static boolean Chek_AtrnAt(boolean Last,Bool_SOrc SOrc)
	{
		while(SOrc.Has_Bool())
		{
			if(SOrc.$Bool()==Last)
			{return false;}
			else
			{Last=!Last;}
		}
		return true;
	}
		public static boolean Try_Chek_AtrnAt(Bool_SOrc SOrc)
		{
			if(!SOrc.Has_Bool())
			{return Chek_AtrnAt(SOrc.$Bool(),SOrc);}
			else
			{throw new NoSuchElementException();}
		}
		public static boolean Chek_AtrnAt_Dfalt(boolean Dfalt,Bool_SOrc SOrc)
		{
			return (SOrc.Has_Bool())?
				Chek_AtrnAt(SOrc.$Bool(),SOrc):
				Dfalt;
		}
			public static boolean No_Stil(Bool_SOrc SOrc)
			{
				return Chek_AtrnAt_Dfalt(true,SOrc);
			}
			public static boolean Som_That_AltrnAt(Bool_SOrc SOrc)
			{
				return Chek_AtrnAt_Dfalt(false,SOrc);
			}
			public static boolean Som_AltrnAtn(Bool_SOrc SOrc)
			{
				if(SOrc.Has_Bool())
				{
					boolean A=SOrc.$Bool();
					if(SOrc.Has_Bool())
					{
						boolean B=SOrc.$Bool();
						return (A!=B)&&Chek_AtrnAt(B,SOrc);
					}
				}
				return false;
			}
}