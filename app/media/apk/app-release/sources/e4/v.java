package e4;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import m2.d0;
import n0.e0;
import s3.h1;
import v3.b2;
import v3.c0;
import v3.c2;
import v3.d2;
import v3.g0;
import v3.t0;
import v3.w0;
import v3.y0;
import v3.y1;
import x3.j6;
import x3.r4;
/* loaded from: classes.dex */
public final class v extends w0 {

    /* renamed from: n  reason: collision with root package name */
    public static final v3.b f1167n = new v3.b("addressTrackerKey");

    /* renamed from: f  reason: collision with root package name */
    public final m f1168f;

    /* renamed from: g  reason: collision with root package name */
    public final d2 f1169g;

    /* renamed from: h  reason: collision with root package name */
    public final f f1170h;

    /* renamed from: i  reason: collision with root package name */
    public final j6 f1171i;

    /* renamed from: j  reason: collision with root package name */
    public final ScheduledExecutorService f1172j;

    /* renamed from: k  reason: collision with root package name */
    public h1 f1173k;

    /* renamed from: l  reason: collision with root package name */
    public Long f1174l;

    /* renamed from: m  reason: collision with root package name */
    public final v3.f f1175m;

    public v(g0 g0Var) {
        r4 r4Var = j6.f3808a;
        v3.f l5 = g0Var.l();
        this.f1175m = l5;
        this.f1170h = new f(new e(this, g0Var));
        this.f1168f = new m();
        d2 n5 = g0Var.n();
        d0.j(n5, "syncContext");
        this.f1169g = n5;
        ScheduledExecutorService m5 = g0Var.m();
        d0.j(m5, "timeService");
        this.f1172j = m5;
        this.f1171i = r4Var;
        l5.h(1, "OutlierDetection lb created.");
    }

    public static boolean g(List list) {
        Iterator it = list.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((c0) it.next()).f3158a.size();
            if (i5 > 1) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList h(m mVar, int i5) {
        ArrayList arrayList = new ArrayList();
        for (l lVar : mVar.values()) {
            if (lVar.c() >= i5) {
                arrayList.add(lVar);
            }
        }
        return arrayList;
    }

    @Override // v3.w0
    public final y1 a(t0 t0Var) {
        Long valueOf;
        v3.f fVar = this.f1175m;
        fVar.i(1, "Received resolution result: {0}", t0Var);
        o oVar = (o) t0Var.c;
        ArrayList arrayList = new ArrayList();
        for (c0 c0Var : t0Var.f3275a) {
            arrayList.addAll(c0Var.f3158a);
        }
        m mVar = this.f1168f;
        mVar.keySet().retainAll(arrayList);
        for (l lVar : mVar.c.values()) {
            lVar.f1141a = oVar;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SocketAddress socketAddress = (SocketAddress) it.next();
            HashMap hashMap = mVar.c;
            if (!hashMap.containsKey(socketAddress)) {
                hashMap.put(socketAddress, new l(oVar));
            }
        }
        y0 y0Var = oVar.f1153g.f4170a;
        f fVar2 = this.f1170h;
        fVar2.i(y0Var);
        if (oVar.f1151e == null && oVar.f1152f == null) {
            h1 h1Var = this.f1173k;
            if (h1Var != null) {
                h1Var.a();
                this.f1174l = null;
                for (l lVar2 : mVar.c.values()) {
                    if (lVar2.e()) {
                        lVar2.g();
                    }
                    lVar2.f1144e = 0;
                }
            }
        } else {
            Long l5 = this.f1174l;
            Long l6 = oVar.f1148a;
            if (l5 == null) {
                valueOf = l6;
            } else {
                valueOf = Long.valueOf(Math.max(0L, l6.longValue() - (((r4) this.f1171i).a() - this.f1174l.longValue())));
            }
            h1 h1Var2 = this.f1173k;
            if (h1Var2 != null) {
                h1Var2.a();
                for (l lVar3 : mVar.c.values()) {
                    lVar3.f1142b.k();
                    lVar3.c.k();
                }
            }
            e0 e0Var = new e0(this, oVar, fVar, 8);
            long longValue = valueOf.longValue();
            long longValue2 = l6.longValue();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            ScheduledExecutorService scheduledExecutorService = this.f1172j;
            d2 d2Var = this.f1169g;
            d2Var.getClass();
            c2 c2Var = new c2(e0Var);
            this.f1173k = new h1(c2Var, scheduledExecutorService.scheduleWithFixedDelay(new b2(d2Var, c2Var, e0Var, longValue2), longValue, longValue2, timeUnit), 0);
        }
        v3.c cVar = v3.c.f3155b;
        fVar2.d(new t0(t0Var.f3275a, t0Var.f3276b, oVar.f1153g.f4171b));
        return y1.f3315e;
    }

    @Override // v3.w0
    public final void c(y1 y1Var) {
        this.f1170h.c(y1Var);
    }

    @Override // v3.w0
    public final void f() {
        this.f1170h.f();
    }
}
