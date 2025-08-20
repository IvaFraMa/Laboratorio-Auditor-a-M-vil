package x4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class w0 extends c5.b {

    /* renamed from: b  reason: collision with root package name */
    public final c5.m f4224b;
    public c5.m c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ x0 f4225d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f4226e;

    public w0(c5.m mVar, x0 x0Var, Object obj) {
        this.f4225d = x0Var;
        this.f4226e = obj;
        this.f4224b = mVar;
    }

    @Override // c5.b
    public final void b(Object obj, Object obj2) {
        boolean z5;
        c5.m mVar;
        c5.m mVar2 = (c5.m) obj;
        if (obj2 == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        c5.m mVar3 = this.f4224b;
        if (z5) {
            mVar = mVar3;
        } else {
            mVar = this.c;
        }
        if (mVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c5.m.c;
            while (!atomicReferenceFieldUpdater.compareAndSet(mVar2, this, mVar)) {
                if (atomicReferenceFieldUpdater.get(mVar2) != this) {
                    return;
                }
            }
            if (z5) {
                c5.m mVar4 = this.c;
                h4.i.d(mVar4);
                mVar3.j(mVar4);
            }
        }
    }

    @Override // c5.b
    public final g1.d c(Object obj) {
        c5.m mVar = (c5.m) obj;
        if (this.f4225d.A() == this.f4226e) {
            return null;
        }
        return c5.k.f548a;
    }
}
