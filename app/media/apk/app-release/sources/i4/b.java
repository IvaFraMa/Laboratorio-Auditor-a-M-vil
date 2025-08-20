package i4;

import p4.l;
import x4.q;
/* loaded from: classes.dex */
public abstract class b implements i {
    public final l c;

    /* renamed from: d  reason: collision with root package name */
    public final i f1531d;

    public b(i iVar, q qVar) {
        h4.i.g(iVar, "baseKey");
        this.c = qVar;
        this.f1531d = iVar instanceof b ? ((b) iVar).f1531d : iVar;
    }

    public final h a(h hVar) {
        h4.i.g(hVar, "element");
        return (h) this.c.h(hVar);
    }
}
