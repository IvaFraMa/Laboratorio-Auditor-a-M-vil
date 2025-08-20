package k;

import android.graphics.Insets;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final b f1852e = new b(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f1853a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1854b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1855d;

    public b(int i5, int i6, int i7, int i8) {
        this.f1853a = i5;
        this.f1854b = i6;
        this.c = i7;
        this.f1855d = i8;
    }

    public static b a(int i5, int i6, int i7, int i8) {
        return (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f1852e : new b(i5, i6, i7, i8);
    }

    public final Insets b() {
        return a.a(this.f1853a, this.f1854b, this.c, this.f1855d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1855d == bVar.f1855d && this.f1853a == bVar.f1853a && this.c == bVar.c && this.f1854b == bVar.f1854b;
    }

    public final int hashCode() {
        return (((((this.f1853a * 31) + this.f1854b) * 31) + this.c) * 31) + this.f1855d;
    }

    public final String toString() {
        return "Insets{left=" + this.f1853a + ", top=" + this.f1854b + ", right=" + this.c + ", bottom=" + this.f1855d + '}';
    }
}
