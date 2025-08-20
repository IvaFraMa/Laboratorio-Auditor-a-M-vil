package a2;

import q.c0;
/* loaded from: classes.dex */
public final class d implements Comparable {
    public final m c;

    /* renamed from: d  reason: collision with root package name */
    public final int f34d;

    public d(m mVar, int i5) {
        if (mVar != null) {
            this.c = mVar;
            if (i5 != 0) {
                this.f34d = i5;
                return;
            }
            throw new NullPointerException("Null kind");
        }
        throw new NullPointerException("Null fieldPath");
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(d dVar) {
        int compareTo = this.c.compareTo(dVar.c);
        if (compareTo == 0) {
            return c0.a(this.f34d, dVar.f34d);
        }
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.c.equals(dVar.c) && c0.b(this.f34d, dVar.f34d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() ^ 1000003) * 1000003) ^ c0.d(this.f34d);
    }

    public final String toString() {
        return "Segment{fieldPath=" + this.c + ", kind=" + l.x(this.f34d) + "}";
    }
}
