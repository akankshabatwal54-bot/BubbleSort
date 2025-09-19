package BubbleSort;

public class BubbleSort{
    
	
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    
                	
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] A = {78, 93, 62, 15, 81, 94, 71, 89};

       

        System.out.print("Sorted Array: ");
        for (int num : A) {
            System.out.print(num + " ");
        }
        System.out.println();

       
        int n = A.length;
        int[] top3 = {A[n - 3], A[n - 2], A[n - 1]};
        int[] bottom3 = {A[0], A[1], A[2]};

      
        
        double avgTop3 = (top3[0] + top3[1] + top3[2]) / 3.0;
        double avgBottom3 = (bottom3[0] + bottom3[1] + bottom3[2]) / 3.0;

      
        double diff = avgTop3 - avgBottom3;

        System.out.println("Top 3: " + top3[0] + ", " + top3[1] + ", " + top3[2] + "  Avg =  " + avgTop3);
        System.out.println("Bottom 3: " + bottom3[0] + ", " + bottom3[1] + ", " + bottom3[2] + "  Avg =  " + avgBottom3);
        System.out.println("Difference =  (avg(top3) - avg(bottom3)) = " + diff);
    }
}

