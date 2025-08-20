package x3;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public final class l2 implements v3.m0 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.n0 f3835a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3836b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final v3.x0 f3837d;

    /* renamed from: e  reason: collision with root package name */
    public final x2 f3838e;

    /* renamed from: f  reason: collision with root package name */
    public final n0 f3839f;

    /* renamed from: g  reason: collision with root package name */
    public final ScheduledExecutorService f3840g;

    /* renamed from: h  reason: collision with root package name */
    public final v3.k0 f3841h;

    /* renamed from: i  reason: collision with root package name */
    public final z f3842i;

    /* renamed from: j  reason: collision with root package name */
    public final v3.f f3843j;

    /* renamed from: k  reason: collision with root package name */
    public final List f3844k;

    /* renamed from: l  reason: collision with root package name */
    public final v3.d2 f3845l;

    /* renamed from: m  reason: collision with root package name */
    public final h2 f3846m;

    /* renamed from: n  reason: collision with root package name */
    public volatile List f3847n;

    /* renamed from: o  reason: collision with root package name */
    public j1 f3848o;
    public final g1.i p;

    /* renamed from: q  reason: collision with root package name */
    public s3.h1 f3849q;

    /* renamed from: r  reason: collision with root package name */
    public s3.h1 f3850r;

    /* renamed from: s  reason: collision with root package name */
    public w3 f3851s;

    /* renamed from: v  reason: collision with root package name */
    public p0 f3854v;

    /* renamed from: w  reason: collision with root package name */
    public volatile w3 f3855w;

    /* renamed from: y  reason: collision with root package name */
    public v3.y1 f3857y;

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f3852t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    public final a2 f3853u = new a2(this, 0);

    /* renamed from: x  reason: collision with root package name */
    public volatile v3.u f3856x = v3.u.a(v3.t.f3272f);

    public l2(List list, String str, v3.x0 x0Var, y yVar, ScheduledExecutorService scheduledExecutorService, g1.j jVar, v3.d2 d2Var, x2 x2Var, v3.k0 k0Var, z zVar, c0 c0Var, v3.n0 n0Var, a0 a0Var, ArrayList arrayList) {
        m2.d0.j(list, "addressGroups");
        m2.d0.d("addressGroups is empty", !list.isEmpty());
        for (Object obj : list) {
            m2.d0.j(obj, "addressGroups contains null entry");
        }
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f3847n = unmodifiableList;
        this.f3846m = new h2(0, unmodifiableList);
        this.f3836b = str;
        this.c = null;
        this.f3837d = x0Var;
        this.f3839f = yVar;
        this.f3840g = scheduledExecutorService;
        this.p = (g1.i) jVar.get();
        this.f3845l = d2Var;
        this.f3838e = x2Var;
        this.f3841h = k0Var;
        this.f3842i = zVar;
        m2.d0.j(c0Var, "channelTracer");
        m2.d0.j(n0Var, "logId");
        this.f3835a = n0Var;
        m2.d0.j(a0Var, "channelLogger");
        this.f3843j = a0Var;
        this.f3844k = arrayList;
    }

    public static void h(l2 l2Var, v3.t tVar) {
        l2Var.f3845l.d();
        l2Var.j(v3.u.a(tVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [x3.k2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [x3.m0, java.lang.Object] */
    public static void i(l2 l2Var) {
        boolean z5;
        SocketAddress socketAddress;
        v3.h0 h0Var;
        v3.d2 d2Var = l2Var.f3845l;
        d2Var.d();
        if (l2Var.f3849q == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.n("Should have no reconnectTask scheduled", z5);
        h2 h2Var = l2Var.f3846m;
        if (h2Var.c == 0 && h2Var.f3771d == 0) {
            g1.i iVar = l2Var.p;
            iVar.f1349a = false;
            iVar.b();
        }
        SocketAddress a6 = h2Var.a();
        if (a6 instanceof v3.h0) {
            h0Var = (v3.h0) a6;
            socketAddress = h0Var.f3197d;
        } else {
            socketAddress = a6;
            h0Var = null;
        }
        v3.c cVar = ((v3.c0) ((List) h2Var.f3770b).get(h2Var.c)).f3159b;
        String str = (String) cVar.f3156a.get(v3.c0.f3157d);
        ?? obj = new Object();
        obj.f3866a = "unknown-authority";
        obj.f3867b = v3.c.f3155b;
        if (str == null) {
            str = l2Var.f3836b;
        }
        m2.d0.j(str, "authority");
        obj.f3866a = str;
        obj.f3867b = cVar;
        obj.c = l2Var.c;
        obj.f3868d = h0Var;
        ?? obj2 = new Object();
        obj2.f3814d = l2Var.f3835a;
        g2 g2Var = new g2(l2Var.f3839f.w(socketAddress, obj, obj2), l2Var.f3842i);
        obj2.f3814d = g2Var.b();
        v3.m0 m0Var = (v3.m0) l2Var.f3841h.c.put(Long.valueOf(g2Var.b().c), g2Var);
        l2Var.f3854v = g2Var;
        l2Var.f3852t.add(g2Var);
        Runnable d6 = g2Var.d(new j2(l2Var, g2Var));
        if (d6 != null) {
            d2Var.b(d6);
        }
        l2Var.f3843j.i(2, "Started transport {0}", obj2.f3814d);
    }

    public static String k(v3.y1 y1Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(y1Var.f3326a);
        String str = y1Var.f3327b;
        if (str != null) {
            sb.append("(");
            sb.append(str);
            sb.append(")");
        }
        Throwable th = y1Var.c;
        if (th != null) {
            sb.append("[");
            sb.append(th);
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // v3.m0
    public final v3.n0 b() {
        return this.f3835a;
    }

    public final void j(v3.u uVar) {
        boolean z5;
        this.f3845l.d();
        if (this.f3856x.f3279a != uVar.f3279a) {
            boolean z6 = false;
            if (this.f3856x.f3279a != v3.t.f3273g) {
                z5 = true;
            } else {
                z5 = false;
            }
            m2.d0.n("Cannot transition out of SHUTDOWN to " + uVar, z5);
            this.f3856x = uVar;
            v3.v0 v0Var = (v3.v0) this.f3838e.f4110a;
            if (v0Var != null) {
                z6 = true;
            }
            m2.d0.n("listener is null", z6);
            v0Var.a(uVar);
        }
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.a(this.f3835a.c, "logId");
        C.b(this.f3847n, "addressGroups");
        return C.toString();
    }
}
