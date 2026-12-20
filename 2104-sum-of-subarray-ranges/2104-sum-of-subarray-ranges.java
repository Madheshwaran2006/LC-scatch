import java.util.*;

class Solution {

    // Next Smaller Element
    public int[] nse(int[] arr)
    {
        int n = arr.length;

        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=n-1; i>=0; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }

            nse[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        return nse;
    }

    // Previous Smaller Element
    public int[] pse(int[] arr)
    {
        int n = arr.length;

        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] > arr[i])
            {
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        return pse;
    }

    // Sum of Subarray Minimums
    public long sumofMin(int[] arr)
    {
        int n = arr.length;

        int[] nextsmaller = nse(arr);
        int[] prevsmaller = pse(arr);

        long total = 0;

        for(int i=0; i<n; i++)
        {
            long left = i - prevsmaller[i];
            long right = nextsmaller[i] - i;

            total += ((long) left * right * arr[i]);
        }

        return total;
    }

    // Next Greater Element
    public int[] nge(int[] arr)
    {
        int n = arr.length;

        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=n-1; i>=0; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] <= arr[i])
            {
                st.pop();
            }

            nge[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        return nge;
    }

    // Previous Greater Element
    public int[] pge(int[] arr)
    {
        int n = arr.length;

        int[] pge = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] < arr[i])
            {
                st.pop();
            }

            pge[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        return pge;
    }

    // Sum of Subarray Maximums
    public long sumofMax(int[] arr)
    {
        int n = arr.length;

        int[] nextgreater = nge(arr);
        int[] prevgreater = pge(arr);

        long total = 0;

        for(int i=0; i<n; i++)
        {
            long left = i - prevgreater[i];
            long right = nextgreater[i] - i;

            total += ((long) left * right * arr[i]);
        }

        return total;
    }

    public long subArrayRanges(int[] nums)
    {
        return sumofMax(nums) - sumofMin(nums);
    }
}