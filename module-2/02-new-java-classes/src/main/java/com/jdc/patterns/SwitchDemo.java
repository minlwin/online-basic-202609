package com.jdc.patterns;

public class SwitchDemo {

    public interface MemberStatus {}

    public enum StudentStatus implements MemberStatus {
        Applied, Approved, Finished
    }

    public enum EmployeeStatus implements MemberStatus {
        PreProvation, Provation, Resigned
    }

    // Since Java 21
    public static boolean canAccess(MemberStatus status) {
        return switch (status) {
            case StudentStatus.Approved, EmployeeStatus.Provation -> true;
            case null, default -> false;
        };
    }

    // Before Java 21
    public static boolean canAccess(StudentStatus status) {
        return switch (status) {
            case Applied, Finished -> false;
            case Approved -> true;
        };
    }

    // Before Java 21
    public static boolean canAccess(EmployeeStatus status) {
        return switch (status) {
            case PreProvation, Resigned -> false;
            case Provation -> true;
        };
    }
}
