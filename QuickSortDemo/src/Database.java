import java.util.ArrayList;
import java.util.List;


public class Database {
    private ArrayList registrations = new ArrayList();

    public Database() {

        // Initialize the ArrayList of registrations with simpler data
        registrations.add(new Registration("E", "Tyler Lennon"));
        registrations.add(new Registration("A", "Margaret Finn"));
        registrations.add(new Registration("C", "Zane Hallworth"));
        registrations.add(new Registration("G", "Jodi Gatfield"));
        registrations.add(new Registration("F", "Harvey Kenny"));
        registrations.add(new Registration("W", "Janice Hudson"));
        registrations.add(new Registration("D", "Larry Newman"));
    }

    public void printAll() {
        for (Object obj: registrations) {
            Registration reg = (Registration) obj;
            System.out.println(reg);
        }
    }
    public void quickSort() {

        /* TODO 1: Initialize a high index variable to the size of
                   the registrations array minus 1.  */
        int highIndx = registrations.size() - 1;

        /* TODO 2: Initialize a low index variable to zero*/
        int lowIndx = 0;

        /* TODO 3: Create a Stack to store pairs of low and high indexes for subarrays.
                Use the stack to iteratively perform QuickSort until all subarrays are processed.
 */
        java.util.Stack<int[]> stack = new java.util.Stack<>();
        stack.push(new int[]{lowIndx, highIndx});
        while (!stack.isEmpty()) {
            int[] bounds = stack.pop();
            lowIndx = bounds[0];
            highIndx = bounds[1];

        /* TODO 4: Within the stack-based loop, call the partition() method passing in the current high and low indexes */
            int pivotIndx = partition(highIndx, lowIndx);

        /* TODO 5: Store the pivot index returned by partition() to decide which subarrays to push onto the stack next */

        /* TODO 22: Implement an If-Else-If-Else statement. The If clause is
                   true when the pivot index minus 1 exceeds the low index. */
            if (pivotIndx - 1 > lowIndx) {

        /* TODO 23: When the If clause is true, set the high index equal
                 to the pivot index minus 1 */
                stack.push(new int[]{lowIndx, pivotIndx - 1});

        /* TODO 24: Implement the Else-If clause so it's true when the
                   pivot index plus 1 is less than the high index */
            } else if (pivotIndx + 1 < highIndx) {

        /* TODO 25: When Else-If is true, set the low index equal to the
                 pivot index plus 1 */
                stack.push(new int[]{pivotIndx + 1, highIndx});

        /* TODO 26: When neither the If nor the Else-IF clause is true,
                 implement the Else clause to break out of the
                 while loop and end the sort */
            } else {
                break;
            }
        }

    }
    private int partition(int highIndx, int lowIndx) {

        /* TODO 6: Create a subarray from the registrations array that
                   starts at the low_index and ends at the high_Index
                   plus 1  */
        List subArray = registrations.subList(lowIndx, highIndx + 1);

        /* TODO 7: Initialize the pivot element to the last element in the
                   subarray */
        Registration pivotElement = (Registration) subArray.get(subArray.size() - 1);

        /* TODO 8: Initialize a greater-than index with negative 1  */
        int greaterThanIndx = -1;

        /* TODO 9: Create a for loop initializing a current index variable
                 to zero.
           TODO 10: Set the condition so the loop runs as long as the
                 current index is less than the last index of the subarray.
           TODO 11: Increment the current index at the end of each iteration.
         */
        for (int currentIndx = 0; currentIndx < subArray.size() - 1; currentIndx++) {

        /* TODO 12: Get the element at the current index */
            Registration currentElement = (Registration) subArray.get(currentIndx);

        /* TODO 14: Comment out the print statement below */
        // System.out.println("Pivot: " + pivotElement.license +
        //       ", Current: " + currentElement.license);

        /* TODO 15: Implement an IF statement whose condition is true when
                    the current element's license is less than or equal to
                    the pivot element's license. */
            if (currentElement.license.compareTo(pivotElement.license) <= 0) {

        /* TODO 16: If true, increment the greater-than index  */
                greaterThanIndx++;

        /* TODO 17: Implement a nested IF statement whose condition is true
                    if the greater-than index is less than the current
                    index. */
                if (greaterThanIndx < currentIndx) {

        /* TODO 18: If true, call the swap() method passing in the subarray,
                    the greater-than index, and the current index */
                    swap(subArray, greaterThanIndx, currentIndx);
                }
            }
        }

        /* TODO 19: After the for loop, initialize a pivot index variable
                    equal to the greater-than index plus 1  */
        int pivotIndx = greaterThanIndx + 1;

        /* TODO 20: Call the swap() method passing in the subarray, the
                    pivot index, and the index of the last element in the
                    subarray  */
        swap(subArray, pivotIndx, subArray.size() - 1);

        /* TODO 21: Replace the return with the pivot index plus the
                    low_Index as an offset to the registrations array. */
        return pivotIndx + lowIndx;
    }

    private void swap(List subArray, int i, int j) {
        Registration iElement = (Registration) subArray.get(i);
        Registration jElement = (Registration) subArray.get(j);
        subArray.set(i, jElement);
        subArray.set(j, iElement);
    }


    public static void main(String[] args) {

        Database db = new Database();

        db.quickSort();

        /* TODO 27: Uncomment the last two lines */
        System.out.println("\n******* Sorted ArrayList ******\n");
        db.printAll();

    }

}

