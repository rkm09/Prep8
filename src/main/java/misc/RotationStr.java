package misc;

public class RotationStr {
}

/*
List<String> arr. A sequence [1..n] which is rotated.
Two ops allowed to get it sorted back to the original list.[1..n]
i) Shift from the left [3,2,1] rotated once becomes [2,1,3] -- op any number of time
ii) Swap once any element with any other -- no op can be performed after this.
Return min ops needed to get it to original sorted list of 1..n
 */