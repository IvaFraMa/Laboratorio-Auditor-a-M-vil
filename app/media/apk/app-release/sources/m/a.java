package m;

import z3.m;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1948a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1949b;
    public String[] c;

    /* renamed from: d  reason: collision with root package name */
    public String[] f1950d;

    public a(z3.b bVar) {
        this.f1948a = bVar.f4611a;
        this.c = bVar.f4612b;
        this.f1950d = bVar.c;
        this.f1949b = bVar.f4613d;
    }

    public final void a(z3.a... aVarArr) {
        if (!this.f1948a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        String[] strArr = new String[aVarArr.length];
        for (int i5 = 0; i5 < aVarArr.length; i5++) {
            strArr[i5] = aVarArr[i5].c;
        }
        this.c = strArr;
    }

    public final void b(m... mVarArr) {
        if (!this.f1948a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (mVarArr.length == 0) {
            throw new IllegalArgumentException("At least one TlsVersion is required");
        }
        String[] strArr = new String[mVarArr.length];
        for (int i5 = 0; i5 < mVarArr.length; i5++) {
            strArr[i5] = mVarArr[i5].c;
        }
        this.f1950d = strArr;
    }

    public a(boolean z5) {
        this.f1948a = z5;
    }
}
