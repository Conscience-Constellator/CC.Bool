package CC.Bool;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q2$1.A2$Bool;

@Finishd(Is_Finishd=true)
public interface Prim_ID extends A2$Bool
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean Bool2$1(boolean A,boolean B)
	{return A==B;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean ChR2$Bool(char A,char B)
	{return A==B;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean FlOt2$Bool(float A,float B)
	{return A==B;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean Dubl2$Bool(double A,double B)
	{return A==B;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean Byt2$Bool(byte A,byte B)
	{return A==B;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean Short2$Bool(short A,short B)
	{return A==B;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean Int2$Bool(int A,int B)
	{return A==B;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean Long2$Bool(long A,long B)
	{return A==B;}

	@Finishd(Is_Finishd=true)
	Prim_ID
		ID=new Prim_ID()
		{
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Point2$Bool(Object A,Object B)
			{return A==B;}
		},
		Eqls=new Prim_ID()
		{
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Point2$Bool(Object A,Object B)
			{return A.equals(B);}
		};
}