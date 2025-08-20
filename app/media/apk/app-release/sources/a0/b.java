package a0;

import android.graphics.Rect;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f2a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4d;

    public b(Rect rect) {
        int i5 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        this.f2a = i5;
        this.f3b = i6;
        this.c = i7;
        this.f4d = i8;
        if (i5 <= i7) {
            if (i6 <= i8) {
                return;
            }
            throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i6 + ", bottom: " + i8).toString());
        }
        throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i5 + ", right: " + i7).toString());
    }

    public final int a() {
        return this.f4d - this.f3b;
    }

    public final int b() {
        return this.c - this.f2a;
    }

    public final Rect c() {
        return new Rect(this.f2a, this.f3b, this.c, this.f4d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (h4.i.b(b.class, obj != null ? obj.getClass() : null)) {
            h4.i.e(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
            b bVar = (b) obj;
            return this.f2a == bVar.f2a && this.f3b == bVar.f3b && this.c == bVar.c && this.f4d == bVar.f4d;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f2a * 31) + this.f3b) * 31) + this.c) * 31) + this.f4d;
    }

    public final String toString() {
        return b.class.getSimpleName() + " { [" + this.f2a + ',' + this.f3b + ',' + this.c + ',' + this.f4d + "] }";
    }
}
