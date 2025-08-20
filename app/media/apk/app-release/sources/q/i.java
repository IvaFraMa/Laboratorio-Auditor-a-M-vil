package q;

import java.io.IOException;
import v3.y1;
/* loaded from: classes.dex */
public final class i implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2471d;

    public /* synthetic */ i(int i5, Object obj) {
        this.c = i5;
        this.f2471d = obj;
    }

    private final void a() {
        synchronized (((f1.m) this.f2471d).c) {
            try {
                Object obj = ((f1.m) this.f2471d).f1249d;
                if (((f1.c) obj) != null) {
                    ((f1.c) obj).j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case 0:
                l lVar = (l) this.f2471d;
                k kVar = lVar.f2474l;
                lVar.getClass();
                kVar.onDismiss(null);
                return;
            case 1:
                ((v) this.f2471d).c();
                throw null;
            case 2:
            default:
                ((y3.o) this.f2471d).getClass();
                y3.o oVar = (y3.o) this.f2471d;
                oVar.f4348o.execute(oVar.f4352t);
                synchronized (((y3.o) this.f2471d).f4344k) {
                    Object obj = this.f2471d;
                    ((y3.o) obj).D = Integer.MAX_VALUE;
                    ((y3.o) obj).v();
                }
                ((y3.o) this.f2471d).getClass();
                return;
            case 3:
                a();
                return;
            case 4:
                d2.c cVar = (d2.c) this.f2471d;
                int i5 = d2.c.f884s;
                if (cVar.c()) {
                    cVar.a(d2.c0.c, y1.f3315e);
                    return;
                }
                return;
            case 5:
                ((g.k) this.f2471d).p();
                return;
            case 6:
                io.flutter.plugin.platform.x xVar = (io.flutter.plugin.platform.x) this.f2471d;
                xVar.f1705a.postDelayed(xVar.f1706b, 128L);
                return;
            case 7:
                io.flutter.plugin.platform.y yVar = (io.flutter.plugin.platform.y) this.f2471d;
                yVar.f1707a.getViewTreeObserver().removeOnDrawListener(yVar);
                return;
            case 8:
                Object obj2 = this.f2471d;
                try {
                    if (((y3.c) obj2).f4276k != null && ((y3.c) obj2).f4269d.f1197d > 0) {
                        ((y3.c) obj2).f4276k.s(((y3.c) obj2).f4269d, ((y3.c) obj2).f4269d.f1197d);
                    }
                } catch (IOException e6) {
                    ((y3.o) ((y3.c) obj2).f4271f).r(e6);
                }
                y3.c cVar2 = (y3.c) obj2;
                cVar2.f4269d.getClass();
                try {
                    if (((y3.c) obj2).f4276k != null) {
                        ((y3.c) obj2).f4276k.close();
                    }
                } catch (IOException e7) {
                    ((y3.o) cVar2.f4271f).r(e7);
                }
                try {
                    if (((y3.c) obj2).f4277l != null) {
                        ((y3.c) obj2).f4277l.close();
                        return;
                    }
                    return;
                } catch (IOException e8) {
                    ((y3.o) cVar2.f4271f).r(e8);
                    return;
                }
        }
    }
}
