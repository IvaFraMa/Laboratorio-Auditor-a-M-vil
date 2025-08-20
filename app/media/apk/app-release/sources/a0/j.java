package a0;

import androidx.lifecycle.f0;
import java.math.BigInteger;
/* loaded from: classes.dex */
public final class j implements Comparable {

    /* renamed from: h  reason: collision with root package name */
    public static final j f18h;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f19d;

    /* renamed from: e  reason: collision with root package name */
    public final int f20e;

    /* renamed from: f  reason: collision with root package name */
    public final String f21f;

    /* renamed from: g  reason: collision with root package name */
    public final g4.f f22g = new g4.f(new f0(1, this));

    static {
        new j(0, 0, 0, "");
        f18h = new j(0, 1, 0, "");
        new j(1, 0, 0, "");
    }

    public j(int i5, int i6, int i7, String str) {
        this.c = i5;
        this.f19d = i6;
        this.f20e = i7;
        this.f21f = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j jVar = (j) obj;
        h4.i.g(jVar, "other");
        Object a6 = this.f22g.a();
        h4.i.f(a6, "<get-bigInteger>(...)");
        Object a7 = jVar.f22g.a();
        h4.i.f(a7, "<get-bigInteger>(...)");
        return ((BigInteger) a6).compareTo((BigInteger) a7);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            return this.c == jVar.c && this.f19d == jVar.f19d && this.f20e == jVar.f20e;
        }
        return false;
    }

    public final int hashCode() {
        return ((((527 + this.c) * 31) + this.f19d) * 31) + this.f20e;
    }

    public final String toString() {
        String str;
        String str2 = this.f21f;
        if (!w4.d.K(str2)) {
            str = "-" + str2;
        } else {
            str = "";
        }
        return this.c + '.' + this.f19d + '.' + this.f20e + str;
    }
}
