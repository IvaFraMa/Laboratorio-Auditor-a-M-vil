package k4;

import h4.i;
import i4.h;
import i4.j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: d  reason: collision with root package name */
    public final j f1878d;

    /* renamed from: e  reason: collision with root package name */
    public transient i4.e f1879e;

    public c(i4.e eVar) {
        this(eVar, eVar != null ? eVar.f() : null);
    }

    @Override // i4.e
    public final j f() {
        j jVar = this.f1878d;
        i.d(jVar);
        return jVar;
    }

    @Override // k4.a
    public final void k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        x4.e eVar;
        i4.e eVar2 = this.f1879e;
        if (eVar2 != null && eVar2 != this) {
            j jVar = this.f1878d;
            i.d(jVar);
            h p = jVar.p(i4.f.c);
            i.d(p);
            i4.g gVar = (i4.g) p;
            c5.h hVar = (c5.h) eVar2;
            do {
                atomicReferenceFieldUpdater = c5.h.f536j;
            } while (atomicReferenceFieldUpdater.get(hVar) == c5.i.f542b);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            if (obj instanceof x4.e) {
                eVar = (x4.e) obj;
            } else {
                eVar = null;
            }
            if (eVar != null) {
                eVar.n();
            }
        }
        this.f1879e = b.c;
    }

    public c(i4.e eVar, j jVar) {
        super(eVar);
        this.f1878d = jVar;
    }
}
