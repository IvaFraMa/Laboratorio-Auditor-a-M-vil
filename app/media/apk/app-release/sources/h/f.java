package h;

import x4.x;
/* loaded from: classes.dex */
public final class f extends x {
    @Override // x4.x
    public final void A(g gVar, g gVar2) {
        gVar.f1369b = gVar2;
    }

    @Override // x4.x
    public final void B(g gVar, Thread thread) {
        gVar.f1368a = thread;
    }

    @Override // x4.x
    public final boolean c(h hVar, d dVar) {
        d dVar2 = d.f1362b;
        synchronized (hVar) {
            try {
                if (hVar.f1374d == dVar) {
                    hVar.f1374d = dVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x4.x
    public final boolean d(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.c == obj) {
                    hVar.c = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x4.x
    public final boolean e(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f1375e == gVar) {
                    hVar.f1375e = gVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
