package d2;

import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import v3.n1;
import v3.v1;
import v3.y1;
import z1.w0;
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: n  reason: collision with root package name */
    public static final long f880n;

    /* renamed from: o  reason: collision with root package name */
    public static final long f881o;
    public static final long p;

    /* renamed from: q  reason: collision with root package name */
    public static final long f882q;

    /* renamed from: r  reason: collision with root package name */
    public static final long f883r;

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f884s = 0;

    /* renamed from: a  reason: collision with root package name */
    public w0 f885a;

    /* renamed from: b  reason: collision with root package name */
    public w0 f886b;
    public final r c;

    /* renamed from: d  reason: collision with root package name */
    public final n1 f887d;

    /* renamed from: e  reason: collision with root package name */
    public final q.i f888e;

    /* renamed from: f  reason: collision with root package name */
    public final e2.g f889f;

    /* renamed from: g  reason: collision with root package name */
    public final e2.f f890g;

    /* renamed from: h  reason: collision with root package name */
    public final e2.f f891h;

    /* renamed from: i  reason: collision with root package name */
    public c0 f892i;

    /* renamed from: j  reason: collision with root package name */
    public long f893j;

    /* renamed from: k  reason: collision with root package name */
    public p f894k;

    /* renamed from: l  reason: collision with root package name */
    public final e2.n f895l;

    /* renamed from: m  reason: collision with root package name */
    public final d0 f896m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f880n = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        f881o = timeUnit2.toMillis(1L);
        p = timeUnit2.toMillis(1L);
        f882q = timeUnit.toMillis(10L);
        f883r = timeUnit.toMillis(10L);
    }

    public c(r rVar, n1 n1Var, e2.g gVar, e2.f fVar, e2.f fVar2, d0 d0Var) {
        e2.f fVar3 = e2.f.f1068g;
        this.f892i = c0.c;
        this.f893j = 0L;
        this.c = rVar;
        this.f887d = n1Var;
        this.f889f = gVar;
        this.f890g = fVar2;
        this.f891h = fVar3;
        this.f896m = d0Var;
        this.f888e = new q.i(4, this);
        this.f895l = new e2.n(gVar, fVar, f880n, f881o);
    }

    public final void a(c0 c0Var, y1 y1Var) {
        boolean z5;
        z3.d.x("Only started streams should be closed.", d(), new Object[0]);
        c0 c0Var2 = c0.f900g;
        if (c0Var != c0Var2 && !y1Var.e()) {
            z5 = false;
        } else {
            z5 = true;
        }
        z3.d.x("Can't provide an error when not in an error state.", z5, new Object[0]);
        this.f889f.d();
        HashSet hashSet = l.f941d;
        v1 v1Var = y1Var.f3326a;
        Throwable th = y1Var.c;
        if (th instanceof SSLHandshakeException) {
            th.getMessage().contains("no ciphers available");
        }
        w0 w0Var = this.f886b;
        if (w0Var != null) {
            w0Var.g();
            this.f886b = null;
        }
        w0 w0Var2 = this.f885a;
        if (w0Var2 != null) {
            w0Var2.g();
            this.f885a = null;
        }
        e2.n nVar = this.f895l;
        w0 w0Var3 = nVar.f1096h;
        if (w0Var3 != null) {
            w0Var3.g();
            nVar.f1096h = null;
        }
        this.f893j++;
        v1 v1Var2 = v1.f3282e;
        v1 v1Var3 = y1Var.f3326a;
        if (v1Var3 == v1Var2) {
            nVar.f1094f = 0L;
        } else if (v1Var3 == v1.f3290m) {
            z3.d.p(1, getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", Integer.valueOf(System.identityHashCode(this)));
            nVar.f1094f = nVar.f1093e;
        } else if (v1Var3 == v1.f3297u && this.f892i != c0.f899f) {
            r rVar = this.c;
            rVar.f977b.o();
            rVar.c.o();
        } else if (v1Var3 == v1.f3295s && ((th instanceof UnknownHostException) || (th instanceof ConnectException))) {
            nVar.f1093e = f883r;
        }
        if (c0Var != c0Var2) {
            z3.d.p(1, getClass().getSimpleName(), "(%x) Performing stream teardown", Integer.valueOf(System.identityHashCode(this)));
            h();
        }
        if (this.f894k != null) {
            if (y1Var.e()) {
                z3.d.p(1, getClass().getSimpleName(), "(%x) Closing stream client-side", Integer.valueOf(System.identityHashCode(this)));
                this.f894k.b();
            }
            this.f894k = null;
        }
        this.f892i = c0Var;
        this.f896m.b(y1Var);
    }

    public final void b() {
        z3.d.x("Can only inhibit backoff after in a stopped state", !d(), new Object[0]);
        this.f889f.d();
        this.f892i = c0.c;
        this.f895l.f1094f = 0L;
    }

    public final boolean c() {
        this.f889f.d();
        c0 c0Var = this.f892i;
        return c0Var == c0.f898e || c0Var == c0.f899f;
    }

    public final boolean d() {
        this.f889f.d();
        c0 c0Var = this.f892i;
        return c0Var == c0.f897d || c0Var == c0.f901h || c();
    }

    public abstract void e(Object obj);

    public abstract void f(Object obj);

    public void g() {
        boolean z5;
        boolean z6;
        boolean z7;
        this.f889f.d();
        boolean z8 = true;
        if (this.f894k == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Last call still set", z5, new Object[0]);
        if (this.f886b == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        z3.d.x("Idle timer still set", z6, new Object[0]);
        c0 c0Var = this.f892i;
        c0 c0Var2 = c0.f900g;
        if (c0Var == c0Var2) {
            if (c0Var != c0Var2) {
                z8 = false;
            }
            z3.d.x("Should only perform backoff in an error state", z8, new Object[0]);
            this.f892i = c0.f901h;
            this.f895l.a(new a(this, 0));
            return;
        }
        if (c0Var == c0.c) {
            z7 = true;
        } else {
            z7 = false;
        }
        z3.d.x("Already started", z7, new Object[0]);
        b bVar = new b(this, new f4.c(this.f893j, this));
        r rVar = this.c;
        rVar.getClass();
        v3.g[] gVarArr = {null};
        f1.h a6 = rVar.f978d.a(this.f887d);
        a6.c(rVar.f976a.f1075a, new z1.m(rVar, gVarArr, bVar, 4));
        this.f894k = new p(rVar, gVarArr, a6);
        this.f892i = c0.f897d;
    }

    public void h() {
    }

    public final void i(com.google.protobuf.g0 g0Var) {
        this.f889f.d();
        z3.d.p(1, getClass().getSimpleName(), "(%x) Stream sending: %s", Integer.valueOf(System.identityHashCode(this)), g0Var);
        w0 w0Var = this.f886b;
        if (w0Var != null) {
            w0Var.g();
            this.f886b = null;
        }
        this.f894k.d(g0Var);
    }
}
