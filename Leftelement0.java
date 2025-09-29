package javapractice;

import java.util.Arrays;

public class Leftelement0 {

	

			public static void main(String[] args) 
			{
				int a[]= {2,0,8,0,7,8};
				for(int i=0; i<a.length; i++)
				{
					int temp=0;
					for(int j=i+1; j<a.length;j++)
					{
						if(a[i]<a[j])
						{
							temp=a[i];
							a[i]=a[j];
							a[j]=temp;
						}
					}
				}
				System.out.println(Arrays.toString(a));

			}

		}