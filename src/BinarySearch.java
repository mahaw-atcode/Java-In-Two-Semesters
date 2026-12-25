public class BinarySearch
{
    public static void main(String[] args)
    {
        int[] hello = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        binarySearch(hello, 8);

    }

    public static int binarySearch(int[] array, int item)
    {
        int index = 0;
        int low = 0;
        int high = array.length - 1;
        int mid = (low + high) / 2;

       while (array[mid] != item){

           if(array[mid]  > item )
           {
               high = mid - 1;
           }
           else if(array[mid]  < item)
           {
               high = mid +1;
           }
           else
           {
               return item;
           }
       }
        return index;




    }
 }