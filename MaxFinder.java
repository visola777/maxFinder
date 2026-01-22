public class MaxFinder {
    public static void main(String[] args) {
        int[] a = {3,7,2};
        int max = a[0];
        for (int n : a) if (n > max) max = n;
        System.out.println(max);
    }
}
