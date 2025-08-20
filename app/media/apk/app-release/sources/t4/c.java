package t4;
/* loaded from: classes.dex */
public final class c extends a {
    static {
        new a(1, 0, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.c == cVar.c) {
                    if (this.f2951d == cVar.f2951d) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean f(int i5) {
        return this.c <= i5 && i5 <= this.f2951d;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.c * 31) + this.f2951d;
    }

    public final boolean isEmpty() {
        return this.c > this.f2951d;
    }

    public final String toString() {
        return this.c + ".." + this.f2951d;
    }
}
