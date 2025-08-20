package x3;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class s3 {

    /* renamed from: g  reason: collision with root package name */
    public static final j3.m f4013g = j3.m.a("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");

    /* renamed from: a  reason: collision with root package name */
    public final Long f4014a;

    /* renamed from: b  reason: collision with root package name */
    public final Boolean f4015b;
    public final Integer c;

    /* renamed from: d  reason: collision with root package name */
    public final Integer f4016d;

    /* renamed from: e  reason: collision with root package name */
    public final o5 f4017e;

    /* renamed from: f  reason: collision with root package name */
    public final v1 f4018f;

    public s3(Map map, boolean z5, int i5, int i6) {
        Map map2;
        boolean z6;
        boolean z7;
        Object obj;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        o5 o5Var;
        Map map3;
        boolean z13;
        boolean z14;
        v1 v1Var;
        boolean z15;
        boolean z16;
        this.f4014a = o2.i("timeout", map);
        this.f4015b = o2.b("waitForReady", map);
        Integer f6 = o2.f("maxResponseMessageBytes", map);
        this.c = f6;
        if (f6 != null) {
            if (f6.intValue() >= 0) {
                z16 = true;
            } else {
                z16 = false;
            }
            m2.d0.c(f6, "maxInboundMessageSize %s exceeds bounds", z16);
        }
        Integer f7 = o2.f("maxRequestMessageBytes", map);
        this.f4016d = f7;
        if (f7 != null) {
            if (f7.intValue() >= 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            m2.d0.c(f7, "maxOutboundMessageSize %s exceeds bounds", z15);
        }
        if (z5) {
            map2 = o2.g("retryPolicy", map);
        } else {
            map2 = null;
        }
        if (map2 == null) {
            obj = "maxAttempts cannot be empty";
            o5Var = null;
        } else {
            Integer f8 = o2.f("maxAttempts", map2);
            m2.d0.j(f8, "maxAttempts cannot be empty");
            int intValue = f8.intValue();
            if (intValue >= 2) {
                z6 = true;
            } else {
                z6 = false;
            }
            m2.d0.b(intValue, "maxAttempts must be greater than 1: %s", z6);
            int min = Math.min(intValue, i5);
            Long i7 = o2.i("initialBackoff", map2);
            m2.d0.j(i7, "initialBackoff cannot be empty");
            long longValue = i7.longValue();
            if (longValue > 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            m2.d0.f(z7, "initialBackoffNanos must be greater than 0: %s", longValue);
            Long i8 = o2.i("maxBackoff", map2);
            m2.d0.j(i8, "maxBackoff cannot be empty");
            obj = "maxAttempts cannot be empty";
            long longValue2 = i8.longValue();
            if (longValue2 > 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            m2.d0.f(z8, "maxBackoff must be greater than 0: %s", longValue2);
            Double e6 = o2.e("backoffMultiplier", map2);
            m2.d0.j(e6, "backoffMultiplier cannot be empty");
            double doubleValue = e6.doubleValue();
            if (doubleValue > 0.0d) {
                z9 = true;
            } else {
                z9 = false;
            }
            m2.d0.c(Double.valueOf(doubleValue), "backoffMultiplier must be greater than 0: %s", z9);
            Long i9 = o2.i("perAttemptRecvTimeout", map2);
            if (i9 != null && i9.longValue() < 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            m2.d0.c(i9, "perAttemptRecvTimeout cannot be negative: %s", z10);
            Set r5 = n.r("retryableStatusCodes", map2);
            if (r5 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            t0.a.V("retryableStatusCodes", "%s is required in retry policy", z11);
            t0.a.V("retryableStatusCodes", "%s must not contain OK", !r5.contains(v3.v1.f3282e));
            if (i9 == null && r5.isEmpty()) {
                z12 = false;
            } else {
                z12 = true;
            }
            m2.d0.d("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", z12);
            o5Var = new o5(min, longValue, longValue2, doubleValue, i9, r5);
        }
        this.f4017e = o5Var;
        if (z5) {
            map3 = o2.g("hedgingPolicy", map);
        } else {
            map3 = null;
        }
        if (map3 == null) {
            v1Var = null;
        } else {
            Integer f9 = o2.f("maxAttempts", map3);
            m2.d0.j(f9, obj);
            int intValue2 = f9.intValue();
            if (intValue2 >= 2) {
                z13 = true;
            } else {
                z13 = false;
            }
            m2.d0.b(intValue2, "maxAttempts must be greater than 1: %s", z13);
            int min2 = Math.min(intValue2, i6);
            Long i10 = o2.i("hedgingDelay", map3);
            m2.d0.j(i10, "hedgingDelay cannot be empty");
            long longValue3 = i10.longValue();
            if (longValue3 >= 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            m2.d0.f(z14, "hedgingDelay must not be negative: %s", longValue3);
            Set r6 = n.r("nonFatalStatusCodes", map3);
            if (r6 == null) {
                r6 = Collections.unmodifiableSet(EnumSet.noneOf(v3.v1.class));
            } else {
                t0.a.V("nonFatalStatusCodes", "%s must not contain OK", !r6.contains(v3.v1.f3282e));
            }
            v1Var = new v1(min2, longValue3, r6);
        }
        this.f4018f = v1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s3) {
            s3 s3Var = (s3) obj;
            return x4.x.n(this.f4014a, s3Var.f4014a) && x4.x.n(this.f4015b, s3Var.f4015b) && x4.x.n(this.c, s3Var.c) && x4.x.n(this.f4016d, s3Var.f4016d) && x4.x.n(this.f4017e, s3Var.f4017e) && x4.x.n(this.f4018f, s3Var.f4018f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4014a, this.f4015b, this.c, this.f4016d, this.f4017e, this.f4018f});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f4014a, "timeoutNanos");
        C.b(this.f4015b, "waitForReady");
        C.b(this.c, "maxInboundMessageSize");
        C.b(this.f4016d, "maxOutboundMessageSize");
        C.b(this.f4017e, "retryPolicy");
        C.b(this.f4018f, "hedgingPolicy");
        return C.toString();
    }
}
