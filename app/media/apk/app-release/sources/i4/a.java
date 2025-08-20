package i4;

import p4.p;
/* loaded from: classes.dex */
public abstract class a implements h {
    public final i c;

    public a(i iVar) {
        this.c = iVar;
    }

    @Override // i4.j
    public final Object B(Object obj, p pVar) {
        h4.i.g(pVar, "operation");
        return pVar.g(obj, this);
    }

    @Override // i4.j
    public j d(i iVar) {
        return z3.d.P(this, iVar);
    }

    @Override // i4.h
    public final i getKey() {
        return this.c;
    }

    @Override // i4.j
    public h p(i iVar) {
        return z3.d.s(this, iVar);
    }

    @Override // i4.j
    public final j q(j jVar) {
        h4.i.g(jVar, "context");
        return h4.i.s(this, jVar);
    }
}
