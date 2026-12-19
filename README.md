# Java array exercises

College practice with arrays, indexes and matrix traversal. The two palindrome programs solve the same problem with different memory costs.

## Compare two approaches

Run `java Palindrome.java` from the repository root with JDK 21. Enter the length followed by the values, for example `5 4 8 2 8 4`. Both versions print `Palindrome`. Change the last 4 to 3 and try again.

| Example | What to look for |
| --- | --- |
| [Palindrome](Palindrome.java) | Move two indexes inward. Only constant extra space is needed. |
| [PalindromeCopy](PalindromeCopy.java) | Build a reversed copy and compare it with the original. This takes extra space proportional to the input length. |
| [Matrix](Matrix.java) | Enter nine integers to print three rows of three. |
| [BinarySearch](BinarySearch.java) | The built-in sorted array holds 7 at zero-based index 6. |
| [MissingNumber](MissingNumber.java) | Place distinct values from 0 through n at their indexes in place. The two examples are missing 0 and 2 respectively. |

## Why would the missing number be zero?

For `[3, 1, 2]`, there are three slots and four possible values, 0 through 3. The algorithm leaves 3 alone because slot 3 does not exist. Both 1 and 2 already sit at their own indexes. Slot 0 contains 3, so 0 is missing.

Try `[2, 0, 1]` next. After placement every slot matches its index, so the missing number is the length, 3.

## Automated checks

Run `python3 check.py` with Python 3.9+ and JDK 21 on your PATH. The script compiles all Java sources in a temporary directory and runs [boundary checks](tests/BoundaryChecks.java) with assertions enabled and compares selected console runs with expected results. GitHub Actions runs the same checks on pushes and pull requests.

The later revisions, documentation and checks were prepared with AI assistance.
