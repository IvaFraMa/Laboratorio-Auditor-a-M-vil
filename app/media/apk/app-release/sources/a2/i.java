package a2;

import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class i implements Comparable {

    /* renamed from: d  reason: collision with root package name */
    public static final z1.c f38d;

    /* renamed from: e  reason: collision with root package name */
    public static final r1.g f39e;
    public final p c;

    static {
        z1.c cVar = new z1.c(6);
        f38d = cVar;
        f39e = new r1.g(Collections.emptyList(), cVar);
    }

    public i(p pVar) {
        z3.d.x("Not a document key path: %s", e(pVar), pVar);
        this.c = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static i b() {
        p eVar;
        List emptyList = Collections.emptyList();
        p pVar = p.f51d;
        if (emptyList.isEmpty()) {
            eVar = p.f51d;
        } else {
            eVar = new e(emptyList);
        }
        return new i(eVar);
    }

    public static i c(String str) {
        boolean z5;
        p l5 = p.l(str);
        if (l5.c.size() > 4 && l5.g(0).equals("projects") && l5.g(2).equals("databases") && l5.g(4).equals("documents")) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Tried to parse an invalid key: %s", z5, l5);
        return new i((p) l5.j());
    }

    public static boolean e(p pVar) {
        if (pVar.c.size() % 2 == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(i iVar) {
        return this.c.compareTo(iVar.c);
    }

    public final p d() {
        return (p) this.c.k();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        return this.c.equals(((i) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return this.c.c();
    }
}
