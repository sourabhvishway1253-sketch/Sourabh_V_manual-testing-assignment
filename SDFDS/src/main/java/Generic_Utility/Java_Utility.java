package Generic_Utility;

import java.util.Random;

public class Java_Utility {

	
	/**
	 * This Method is used to Avoid Duplicates
	 * @author HP
	 * @return
	 */
	public int getrandomNum()
	{
		   Random ran = new Random();
		   int rannum = ran.nextInt();
		   return rannum;
	}
}
