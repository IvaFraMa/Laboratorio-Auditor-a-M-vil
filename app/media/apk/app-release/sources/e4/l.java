package e4;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import m2.d0;
import s3.h1;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public o f1141a;

    /* renamed from: d  reason: collision with root package name */
    public Long f1143d;

    /* renamed from: e  reason: collision with root package name */
    public int f1144e;

    /* renamed from: b  reason: collision with root package name */
    public volatile h1 f1142b = new h1((Object) null);
    public h1 c = new h1((Object) null);

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f1145f = new HashSet();

    public l(o oVar) {
        this.f1141a = oVar;
    }

    public final void a(t tVar) {
        if (e() && !tVar.f1162f) {
            tVar.u();
        } else if (!e() && tVar.f1162f) {
            tVar.f1162f = false;
            v3.u uVar = tVar.f1163g;
            if (uVar != null) {
                tVar.f1164h.a(uVar);
                tVar.f1165i.i(2, "Subchannel unejected: {0}", tVar);
            }
        }
        tVar.f1161e = this;
        this.f1145f.add(tVar);
    }

    public final void b(long j5) {
        this.f1143d = Long.valueOf(j5);
        this.f1144e++;
        Iterator it = this.f1145f.iterator();
        while (it.hasNext()) {
            ((t) it.next()).u();
        }
    }

    public final long c() {
        return ((AtomicLong) this.c.c).get() + ((AtomicLong) this.c.f2722b).get();
    }

    public final void d(boolean z5) {
        o oVar = this.f1141a;
        if (oVar.f1151e == null && oVar.f1152f == null) {
            return;
        }
        ((AtomicLong) (z5 ? this.f1142b.f2722b : this.f1142b.c)).getAndIncrement();
    }

    public final boolean e() {
        return this.f1143d != null;
    }

    public final double f() {
        return ((AtomicLong) this.c.f2722b).get() / c();
    }

    public final void g() {
        boolean z5;
        if (this.f1143d != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        d0.n("not currently ejected", z5);
        this.f1143d = null;
        Iterator it = this.f1145f.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            tVar.f1162f = false;
            v3.u uVar = tVar.f1163g;
            if (uVar != null) {
                tVar.f1164h.a(uVar);
                tVar.f1165i.i(2, "Subchannel unejected: {0}", tVar);
            }
        }
    }

    public final String toString() {
        return "AddressTracker{subchannels=" + this.f1145f + '}';
    }
}
