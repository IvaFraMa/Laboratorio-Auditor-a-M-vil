package x4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class s0 extends x0 {

    /* renamed from: e  reason: collision with root package name */
    public final boolean f4214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(p0 p0Var) {
        super(true);
        j jVar;
        boolean z5 = true;
        E(p0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x0.f4227d;
        i iVar = (i) atomicReferenceFieldUpdater.get(this);
        if (iVar instanceof j) {
            jVar = (j) iVar;
        } else {
            jVar = null;
        }
        if (jVar != null) {
            do {
                x0 n5 = jVar.n();
                if (n5.y()) {
                    break;
                }
                i iVar2 = (i) atomicReferenceFieldUpdater.get(n5);
                if (iVar2 instanceof j) {
                    jVar = (j) iVar2;
                    continue;
                } else {
                    jVar = null;
                    continue;
                }
            } while (jVar != null);
            z5 = false;
        } else {
            z5 = false;
        }
        this.f4214e = z5;
    }

    @Override // x4.x0
    public final boolean y() {
        return this.f4214e;
    }
}
