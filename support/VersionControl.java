/** Stand-in for LeetCode's VersionControl; tests set firstBad. */
public class VersionControl {
    static int firstBad;

    boolean isBadVersion(int version) {
        return version >= firstBad;
    }
}
