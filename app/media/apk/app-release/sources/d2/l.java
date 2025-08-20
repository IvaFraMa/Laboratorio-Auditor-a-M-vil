package d2;

import java.util.Arrays;
import java.util.HashSet;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: d  reason: collision with root package name */
    public static final HashSet f941d = new HashSet(Arrays.asList("date", "x-google-backends", "x-google-netmon-label", "x-google-service", "x-google-gfe-request-trace"));

    /* renamed from: a  reason: collision with root package name */
    public final x f942a;

    /* renamed from: b  reason: collision with root package name */
    public final e2.g f943b;
    public final r c;

    public l(e2.g gVar, x xVar, r rVar) {
        this.f943b = gVar;
        this.f942a = xVar;
        this.c = rVar;
    }

    public static boolean a(u1.i0 i0Var) {
        switch (i0Var.ordinal()) {
            case 0:
                throw new IllegalArgumentException("Treated status OK as error");
            case 1:
            case 2:
            case 4:
            case 8:
            case 13:
            case 14:
            case 16:
                return false;
            case 3:
            case 5:
            case 6:
            case 7:
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
            case 11:
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 15:
                return true;
            default:
                throw new IllegalArgumentException("Unknown gRPC status code: " + i0Var);
        }
    }
}
