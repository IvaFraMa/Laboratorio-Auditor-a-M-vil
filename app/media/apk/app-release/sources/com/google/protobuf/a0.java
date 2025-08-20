package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class a0 {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final x1 f649a = new x1(16);

    /* renamed from: b  reason: collision with root package name */
    public boolean f650b;

    static {
        new a0(0);
    }

    public a0() {
    }

    public static void b(u uVar, x2 x2Var, int i5, Object obj) {
        int intValue;
        if (x2Var == x2.f814f) {
            uVar.F0(i5, 3);
            ((b) obj).e(uVar);
            uVar.F0(i5, 4);
            return;
        }
        uVar.F0(i5, x2Var.f817d);
        switch (x2Var.ordinal()) {
            case 0:
                uVar.y0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                uVar.w0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                uVar.J0(((Long) obj).longValue());
                return;
            case 3:
                uVar.J0(((Long) obj).longValue());
                return;
            case 4:
                uVar.A0(((Integer) obj).intValue());
                return;
            case 5:
                uVar.y0(((Long) obj).longValue());
                return;
            case 6:
                uVar.w0(((Integer) obj).intValue());
                return;
            case 7:
                uVar.q0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (!(obj instanceof n)) {
                    uVar.E0((String) obj);
                    return;
                }
                break;
            case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                ((b) obj).e(uVar);
                return;
            case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                uVar.C0((b) obj);
                return;
            case 11:
                if (!(obj instanceof n)) {
                    byte[] bArr = (byte[]) obj;
                    uVar.s0(bArr, bArr.length);
                    return;
                }
                break;
            case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                uVar.H0(((Integer) obj).intValue());
                return;
            case 13:
                if (obj instanceof l0) {
                    intValue = ((l0) obj).a();
                } else {
                    intValue = ((Integer) obj).intValue();
                }
                uVar.A0(intValue);
                return;
            case 14:
                uVar.w0(((Integer) obj).intValue());
                return;
            case 15:
                uVar.y0(((Long) obj).longValue());
                return;
            case 16:
                int intValue2 = ((Integer) obj).intValue();
                uVar.H0((intValue2 >> 31) ^ (intValue2 << 1));
                return;
            case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long longValue = ((Long) obj).longValue();
                uVar.J0((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
        uVar.u0((n) obj);
    }

    public final void a() {
        x1 x1Var;
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.f650b) {
            return;
        }
        int i5 = 0;
        while (true) {
            x1Var = this.f649a;
            if (i5 >= x1Var.f808d.size()) {
                break;
            }
            Map.Entry h5 = x1Var.h(i5);
            if (h5.getValue() instanceof g0) {
                g0 g0Var = (g0) h5.getValue();
                g0Var.getClass();
                q1 q1Var = q1.c;
                q1Var.getClass();
                q1Var.a(g0Var.getClass()).i(g0Var);
                g0Var.o();
            }
            i5++;
        }
        if (!x1Var.f810f) {
            if (x1Var.f808d.size() <= 0) {
                Iterator it = x1Var.i().iterator();
                if (it.hasNext()) {
                    a2.l.u(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            } else {
                a2.l.u(x1Var.h(0).getKey());
                throw null;
            }
        }
        if (!x1Var.f810f) {
            if (x1Var.f809e.isEmpty()) {
                unmodifiableMap = Collections.emptyMap();
            } else {
                unmodifiableMap = Collections.unmodifiableMap(x1Var.f809e);
            }
            x1Var.f809e = unmodifiableMap;
            if (x1Var.f812h.isEmpty()) {
                unmodifiableMap2 = Collections.emptyMap();
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(x1Var.f812h);
            }
            x1Var.f812h = unmodifiableMap2;
            x1Var.f810f = true;
        }
        this.f650b = true;
    }

    public final Object clone() {
        a0 a0Var = new a0();
        x1 x1Var = this.f649a;
        if (x1Var.f808d.size() <= 0) {
            Iterator it = x1Var.i().iterator();
            if (!it.hasNext()) {
                return a0Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            a2.l.u(entry.getKey());
            entry.getValue();
            throw null;
        }
        Map.Entry h5 = x1Var.h(0);
        a2.l.u(h5.getKey());
        h5.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        return this.f649a.equals(((a0) obj).f649a);
    }

    public final int hashCode() {
        return this.f649a.hashCode();
    }

    public a0(int i5) {
        a();
        a();
    }
}
