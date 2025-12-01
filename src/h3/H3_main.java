package h3;

public class H3_main {

	public static void main(String[] args)
	{
		/*
		int[] x = {1,2,3};
		int[] y = {3,1,2};
		
		boolean ergebnis = compareArraysVal(x, y);
		//System.out.print(ergebnis);
		*/
		
	}
	
	public static boolean compareArraysVal(int[] a, int[] b)
	{
		if(a.length != b.length)
		{
			return false;
		}
		
		//Für jede Zahl in a prüfen, ob sie gleich oft in b vorkommt
		for(int i = 0; i < a.length; i++)
		{
			int wert = a[i];
			
			int countA = 0;
			int countB = 0;
			
			//Häufigkeit in Array a zählen
			for (int j = 0; j < a.length; j++)
			{
				if(a[j] == wert)
				{
					countA++;
				}
			}
			
			//Häufigkeit in Array b zählen
			for(int k = 0; k < b.length; k++)
			{
				if(b[k] == wert)
				{
					countB++;
				}
			}
			
			
			if(countA != countB)
			{
				return false;
			}
			
		}
		
		return true;
	}
	
}
