package a2;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class k implements Iterable {
    public final r1.d c;

    /* renamed from: d  reason: collision with root package name */
    public final r1.g f42d;

    public k(r1.d dVar, r1.g gVar) {
        this.c = dVar;
        this.f42d = gVar;
    }

    public final boolean equals(Object obj) {
        r1.f fVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.c.size() != kVar.c.size()) {
            return false;
        }
        Iterator it = this.f42d.iterator();
        Iterator it2 = kVar.f42d.iterator();
        do {
            fVar = (r1.f) it;
            if (!fVar.hasNext()) {
                return true;
            }
        } while (((g) fVar.next()).equals((g) ((r1.f) it2).next()));
        return false;
    }

    public final k f(i iVar) {
        r1.d dVar = this.c;
        g gVar = (g) dVar.g(iVar);
        return gVar == null ? this : new k(dVar.n(iVar), this.f42d.h(gVar));
    }

    public final int hashCode() {
        Iterator it = this.f42d.iterator();
        int i5 = 0;
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                g gVar = (g) fVar.next();
                int hashCode = ((n) gVar).f45b.c.hashCode();
                i5 = ((n) gVar).f48f.hashCode() + ((hashCode + (i5 * 31)) * 31);
            } else {
                return i5;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f42d.iterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = this.f42d.iterator();
        boolean z5 = true;
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                g gVar = (g) fVar.next();
                if (z5) {
                    z5 = false;
                } else {
                    sb.append(", ");
                }
                sb.append(gVar);
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
