public class BoundaryChecks {
    public static void main(String[] args) {
        MissingNumber demo = new MissingNumber();
        assert demo.missingNumber(new int[]{}) == 0;
        assert demo.missingNumber(new int[]{2, 0, 1}) == 3;
        assert demo.missingNumber(new int[]{3, 2, 0}) == 1;
        assert BinarySearch.search(new int[]{}, 0) == -1;
        assert BinarySearch.search(new int[]{-2, 0, 1}, -2) == 0;
        assert BinarySearch.search(new int[]{1, 3}, 2) == -1;
        System.out.println("Boundary checks passed.");
    }
}
