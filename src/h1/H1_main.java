package h1;

public class H1_main {

	public static void main(String[] args)
	{
		/*		
		int[] x = {1,2,3,4,5};
		int[] y = {5,4,3,2,1};
		
		boolean ergebnis = isMirrorArray(x, y);
		
		//System.out.print(ergebnis);
		*/
	}
	
	public static boolean isMirrorArray(int[] a, int[] b)
	{
		if(a.length != b.length)
		{
			return false;		
		}
		
		int max = a.length -1;		//5,4,3,2,1
		
		for(int i = 0; i < a.length; i++)
		{
			if(a[i] != b[max-i])
			{
				return false;
			}
			
		}
		
				
		return true;
		
	}
	
}
