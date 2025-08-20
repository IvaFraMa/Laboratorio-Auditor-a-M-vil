package com.google.protobuf;
/* loaded from: classes.dex */
public final class s1 implements g1 {

    /* renamed from: a  reason: collision with root package name */
    public final b f782a;

    /* renamed from: b  reason: collision with root package name */
    public final String f783b;
    public final Object[] c;

    /* renamed from: d  reason: collision with root package name */
    public final int f784d;

    public s1(g0 g0Var, String str, Object[] objArr) {
        char charAt;
        this.f782a = g0Var;
        this.f783b = str;
        this.c = objArr;
        int charAt2 = str.charAt(0);
        if (charAt2 >= 55296) {
            int i5 = charAt2 & 8191;
            int i6 = 1;
            int i7 = 13;
            while (true) {
                int i8 = i6 + 1;
                charAt = str.charAt(i6);
                if (charAt < 55296) {
                    break;
                }
                i5 |= (charAt & 8191) << i7;
                i7 += 13;
                i6 = i8;
            }
            charAt2 = i5 | (charAt << i7);
        }
        this.f784d = charAt2;
    }

    public final b a() {
        return this.f782a;
    }

    public final Object[] b() {
        return this.c;
    }

    public final String c() {
        return this.f783b;
    }

    public final int d() {
        int i5 = this.f784d;
        if ((i5 & 1) != 0) {
            return 1;
        }
        return (i5 & 4) == 4 ? 3 : 2;
    }
}
