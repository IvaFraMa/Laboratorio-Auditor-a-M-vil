package o3;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m2.a2;
import m2.h2;
import u1.j0;
/* loaded from: classes.dex */
public final class a extends Exception {
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2305d;

    public a(j0 j0Var, Throwable th) {
        super(j0Var != null ? j0Var.getMessage() : "", th);
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (th == null || th.getMessage() == null) {
            str = "Operation was attempted past the valid range.";
        } else {
            str = "Operation was attempted past the valid range.";
            if (th.getMessage().contains(":")) {
                Matcher matcher = Pattern.compile("([A-Z_]{3,25}):\\s(.*)").matcher(th.getMessage());
                if (matcher.find()) {
                    String trim = matcher.group(1).trim();
                    str2 = "out-of-range";
                    String trim2 = matcher.group(2).trim();
                    trim.getClass();
                    char c = 65535;
                    switch (trim.hashCode()) {
                        case -1842427240:
                            if (trim.equals("DATA_LOSS")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1711692763:
                            if (trim.equals("INVALID_ARGUMENT")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -1416305653:
                            if (trim.equals("PERMISSION_DENIED")) {
                                c = 2;
                                break;
                            }
                            break;
                        case -1031784143:
                            if (trim.equals("CANCELLED")) {
                                c = 3;
                                break;
                            }
                            break;
                        case -1025686472:
                            if (trim.equals("RESOURCE_EXHAUSTED")) {
                                c = 4;
                                break;
                            }
                            break;
                        case -849706474:
                            if (trim.equals("UNAUTHENTICATED")) {
                                c = 5;
                                break;
                            }
                            break;
                        case -476794961:
                            if (trim.equals("ABORTED")) {
                                c = 6;
                                break;
                            }
                            break;
                        case -376214182:
                            if (trim.equals("DEADLINE_EXCEEDED")) {
                                c = 7;
                                break;
                            }
                            break;
                        case 433141802:
                            if (trim.equals("UNKNOWN")) {
                                c = '\b';
                                break;
                            }
                            break;
                        case 695165606:
                            if (trim.equals("OUT_OF_RANGE")) {
                                c = '\t';
                                break;
                            }
                            break;
                        case 979228314:
                            if (trim.equals("FAILED_PRECONDITION")) {
                                c = '\n';
                                break;
                            }
                            break;
                        case 1023286998:
                            if (trim.equals("NOT_FOUND")) {
                                c = 11;
                                break;
                            }
                            break;
                        case 1353037501:
                            if (trim.equals("INTERNAL")) {
                                c = '\f';
                                break;
                            }
                            break;
                        case 1487498288:
                            if (trim.equals("UNAVAILABLE")) {
                                c = '\r';
                                break;
                            }
                            break;
                        case 1661336131:
                            if (trim.equals("ALREADY_EXISTS")) {
                                c = 14;
                                break;
                            }
                            break;
                        case 1854913705:
                            if (trim.equals("UNIMPLEMENTED")) {
                                c = 15;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            str4 = "Unrecoverable data loss or corruption.";
                            str3 = "data-loss";
                            break;
                        case 1:
                            str4 = "Client specified an invalid argument. Note that this differs from failed-precondition. invalid-argument indicates arguments that are problematic regardless of the state of the system (e.g., an invalid field name).";
                            str3 = "invalid-argument";
                            break;
                        case 2:
                            str3 = "permission-denied";
                            str4 = "The caller does not have permission to execute the specified operation.";
                            break;
                        case 3:
                            str4 = "The operation was cancelled (typically by the caller).";
                            str3 = "cancelled";
                            break;
                        case 4:
                            str3 = "resource-exhausted";
                            str4 = "Some resource has been exhausted, perhaps a per-user quota, or perhaps the entire file system is out of space.";
                            break;
                        case 5:
                            str3 = "unauthenticated";
                            str4 = "The request does not have valid authentication credentials for the operation.";
                            break;
                        case 6:
                            str4 = "The operation was aborted, typically due to a concurrency issue like transaction aborts, etc.";
                            str3 = "aborted";
                            break;
                        case 7:
                            str4 = "Deadline expired before operation could complete. For operations that change the state of the system, this error may be returned even if the operation has completed successfully. For example, a successful response from a server could have been delayed long enough for the deadline to expire.";
                            str3 = "deadline-exceeded";
                            break;
                        case '\b':
                            str3 = "unknown";
                            str4 = "Operation is not implemented or not supported/enabled.";
                            break;
                        case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            str4 = str;
                            str3 = str2;
                            break;
                        case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            str4 = trim2.contains("index") ? trim2 : "Operation was rejected because the system is not in a state required for the operation's execution. If performing a query, ensure it has been indexed via the Firebase console.";
                            str3 = "failed-precondition";
                            break;
                        case 11:
                            str4 = "Some requested document was not found.";
                            str3 = "not-found";
                            break;
                        case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            str4 = "Internal errors. Means some invariants expected by underlying system has been broken. If you see one of these errors, something is very broken.";
                            str3 = "internal";
                            break;
                        case '\r':
                            str3 = "unavailable";
                            str4 = "The service is currently unavailable. This is a most likely a transient condition and may be corrected by retrying with a backoff.";
                            break;
                        case 14:
                            str4 = "Some document that we attempted to create already exists.";
                            str3 = "already-exists";
                            break;
                        case 15:
                            str3 = "unimplemented";
                            str4 = "Operation is not implemented or not supported/enabled.";
                            break;
                        default:
                            str3 = null;
                            str4 = null;
                            break;
                    }
                    if (str3 != null && j0Var != null) {
                        switch (j0Var.c.ordinal()) {
                            case 1:
                                str4 = "The operation was cancelled (typically by the caller).";
                                str5 = "cancelled";
                                break;
                            case 2:
                                str4 = "Unknown error or an error from a different error domain.";
                                str5 = "unknown";
                                break;
                            case 3:
                                str4 = "Client specified an invalid argument. Note that this differs from failed-precondition. invalid-argument indicates arguments that are problematic regardless of the state of the system (e.g., an invalid field name).";
                                str5 = "invalid-argument";
                                break;
                            case 4:
                                str4 = "Deadline expired before operation could complete. For operations that change the state of the system, this error may be returned even if the operation has completed successfully. For example, a successful response from a server could have been delayed long enough for the deadline to expire.";
                                str5 = "deadline-exceeded";
                                break;
                            case 5:
                                str4 = "Some requested document was not found.";
                                str5 = "not-found";
                                break;
                            case 6:
                                str4 = "Some document that we attempted to create already exists.";
                                str5 = "already-exists";
                                break;
                            case 7:
                                str5 = "permission-denied";
                                str4 = "The caller does not have permission to execute the specified operation.";
                                break;
                            case 8:
                                str5 = "resource-exhausted";
                                str4 = "Some resource has been exhausted, perhaps a per-user quota, or perhaps the entire file system is out of space.";
                                break;
                            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                str4 = ((j0Var.getMessage() == null || !j0Var.getMessage().contains("query requires an index")) && !j0Var.getMessage().contains("ensure it has been indexed")) ? "Operation was rejected because the system is not in a state required for the operation's execution. If performing a query, ensure it has been indexed via the Firebase console." : j0Var.getMessage();
                                str5 = "failed-precondition";
                                break;
                            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                str4 = "The operation was aborted, typically due to a concurrency issue like transaction aborts, etc.";
                                str5 = "aborted";
                                break;
                            case 11:
                                str4 = str;
                                str5 = str2;
                                break;
                            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                                str5 = "unimplemented";
                                str4 = "Operation is not implemented or not supported/enabled.";
                                break;
                            case 13:
                                str4 = "Internal errors. Means some invariants expected by underlying system has been broken. If you see one of these errors, something is very broken.";
                                str5 = "internal";
                                break;
                            case 14:
                                str5 = "unavailable";
                                str4 = "The service is currently unavailable. This is a most likely a transient condition and may be corrected by retrying with a backoff.";
                                break;
                            case 15:
                                str4 = "Unrecoverable data loss or corruption.";
                                str5 = "data-loss";
                                break;
                            case 16:
                                str5 = "unauthenticated";
                                str4 = "The request does not have valid authentication credentials for the operation.";
                                break;
                            default:
                                str4 = "An unknown error occurred";
                                str5 = "unknown";
                                break;
                        }
                    } else {
                        str5 = str3;
                    }
                    this.c = str5;
                    this.f2305d = str4;
                }
            }
        }
        str2 = "out-of-range";
        str3 = null;
        str4 = null;
        if (str3 != null) {
        }
        str5 = str3;
        this.c = str5;
        this.f2305d = str4;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f2305d;
    }
}
