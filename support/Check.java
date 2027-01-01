import java.util.Objects;

/** Tiny assertion helper, so the tests need no libraries. */
public class Check {
    static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("expected " + expected + " but got " + actual);
        }
    }
}
