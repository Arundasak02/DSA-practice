package dev.practice.dsa.arrays;

/*
 * D02 — Product of array except self
 * Return long[] products excluding each index, without division. Length >=2; every intermediate/product fits long. O(n) time, O(1) auxiliary space excluding output.
 * Inputs are non-null; do not mutate them unless explicitly allowed.
 * General DSA foundation; not a claim about any company interview.
 * Run: ./mvnw -Dtest=ProductExceptSelfTest test
 */
public class ProductExceptSelf {


  public long[] products(int[] values) {
   long [] leftArray = new long[values.length];
   long [] rightArray = new long[values.length];
   long [] resultArray = new long [values.length];

   leftArray[0]=1;
   int product =1;
   for (int i=1;i< values.length;i++)
    {
      product =  values[i - 1] * product;
      leftArray[i] =product;
    }
      rightArray[values.length-1]=1;
     product =1;
    for (int i= values.length-2;i>= 0;i--)
    {
      product = product * values[i + 1];
      rightArray[i] =product;
    }

    for(int i=0;i< values.length;i++)

    {
      resultArray[i] = leftArray[i]*rightArray[i];
    }
     return resultArray;

  }
}
