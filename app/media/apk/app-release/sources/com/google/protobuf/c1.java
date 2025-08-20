package com.google.protobuf;
/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: a  reason: collision with root package name */
    public final q.w f662a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f663b;
    public final Object c;

    public c1(t2 t2Var, x2 x2Var, Object obj) {
        this.f662a = new q.w(t2Var, "", x2Var, obj);
        this.c = obj;
    }

    public static int a(q.w wVar, Object obj, Object obj2) {
        int o02;
        n nVar;
        int c;
        int m02;
        int intValue;
        n nVar2;
        int c6;
        int m03;
        int intValue2;
        x2 x2Var = (x2) wVar.f2501a;
        int i5 = a0.c;
        int i6 = 1;
        int k02 = u.k0(1);
        u2 u2Var = x2.f814f;
        if (x2Var == u2Var) {
            k02 *= 2;
        }
        switch (x2Var.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                o02 = 8;
                break;
            case 1:
                ((Float) obj).floatValue();
                o02 = 4;
                break;
            case 2:
                o02 = u.o0(((Long) obj).longValue());
                break;
            case 3:
                o02 = u.o0(((Long) obj).longValue());
                break;
            case 4:
                o02 = u.c0(((Integer) obj).intValue());
                break;
            case 5:
            case 15:
                ((Long) obj).longValue();
                o02 = 8;
                break;
            case 6:
            case 14:
                ((Integer) obj).intValue();
                o02 = 4;
                break;
            case 7:
                ((Boolean) obj).booleanValue();
                o02 = 1;
                break;
            case 8:
                if (obj instanceof n) {
                    nVar = (n) obj;
                    c = nVar.size();
                    m02 = u.m0(c);
                    o02 = c + m02;
                    break;
                } else {
                    o02 = u.j0((String) obj);
                    break;
                }
            case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                o02 = ((g0) ((b) obj)).c(null);
                break;
            case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                c = ((g0) ((b) obj)).c(null);
                m02 = u.m0(c);
                o02 = c + m02;
                break;
            case 11:
                if (obj instanceof n) {
                    nVar = (n) obj;
                    c = nVar.size();
                    m02 = u.m0(c);
                    o02 = c + m02;
                    break;
                } else {
                    c = ((byte[]) obj).length;
                    m02 = u.m0(c);
                    o02 = c + m02;
                }
            case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                o02 = u.m0(((Integer) obj).intValue());
                break;
            case 13:
                if (obj instanceof l0) {
                    intValue = ((l0) obj).a();
                } else {
                    intValue = ((Integer) obj).intValue();
                }
                o02 = u.c0(intValue);
                break;
            case 16:
                int intValue3 = ((Integer) obj).intValue();
                o02 = u.m0((intValue3 >> 31) ^ (intValue3 << 1));
                break;
            case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long longValue = ((Long) obj).longValue();
                o02 = u.o0((longValue >> 63) ^ (longValue << 1));
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        int i7 = o02 + k02;
        x2 x2Var2 = (x2) wVar.c;
        int k03 = u.k0(2);
        if (x2Var2 == u2Var) {
            k03 *= 2;
        }
        switch (x2Var2.ordinal()) {
            case 0:
                ((Double) obj2).doubleValue();
                i6 = 8;
                break;
            case 1:
                ((Float) obj2).floatValue();
                i6 = 4;
                break;
            case 2:
                i6 = u.o0(((Long) obj2).longValue());
                break;
            case 3:
                i6 = u.o0(((Long) obj2).longValue());
                break;
            case 4:
                i6 = u.c0(((Integer) obj2).intValue());
                break;
            case 5:
            case 15:
                ((Long) obj2).longValue();
                i6 = 8;
                break;
            case 6:
            case 14:
                ((Integer) obj2).intValue();
                i6 = 4;
                break;
            case 7:
                ((Boolean) obj2).booleanValue();
                break;
            case 8:
                if (obj2 instanceof n) {
                    nVar2 = (n) obj2;
                    c6 = nVar2.size();
                    m03 = u.m0(c6);
                    i6 = m03 + c6;
                    break;
                } else {
                    i6 = u.j0((String) obj2);
                    break;
                }
            case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                i6 = ((g0) ((b) obj2)).c(null);
                break;
            case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                c6 = ((g0) ((b) obj2)).c(null);
                m03 = u.m0(c6);
                i6 = m03 + c6;
                break;
            case 11:
                if (obj2 instanceof n) {
                    nVar2 = (n) obj2;
                    c6 = nVar2.size();
                    m03 = u.m0(c6);
                    i6 = m03 + c6;
                    break;
                } else {
                    c6 = ((byte[]) obj2).length;
                    m03 = u.m0(c6);
                    i6 = m03 + c6;
                }
            case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                i6 = u.m0(((Integer) obj2).intValue());
                break;
            case 13:
                if (obj2 instanceof l0) {
                    intValue2 = ((l0) obj2).a();
                } else {
                    intValue2 = ((Integer) obj2).intValue();
                }
                i6 = u.c0(intValue2);
                break;
            case 16:
                int intValue4 = ((Integer) obj2).intValue();
                i6 = u.m0((intValue4 >> 31) ^ (intValue4 << 1));
                break;
            case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long longValue2 = ((Long) obj2).longValue();
                i6 = u.o0((longValue2 >> 63) ^ (longValue2 << 1));
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return i6 + k03 + i7;
    }

    public static void b(u uVar, q.w wVar, Object obj, Object obj2) {
        a0.b(uVar, (x2) wVar.f2501a, 1, obj);
        a0.b(uVar, (x2) wVar.c, 2, obj2);
    }
}
