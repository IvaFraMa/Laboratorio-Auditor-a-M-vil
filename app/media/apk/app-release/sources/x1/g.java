package x1;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import v3.d2;
import v3.s1;
import x3.t5;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3418a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3419b;
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3420d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f3421e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f3422f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f3423g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f3424h;

    /* renamed from: i  reason: collision with root package name */
    public final Object f3425i;

    public g(Context context, e2.g gVar, i iVar, v1.f fVar, h4.i iVar2, h4.i iVar3, d2.v vVar) {
        this.f3418a = 0;
        this.c = context;
        this.f3420d = gVar;
        this.f3421e = iVar;
        this.f3422f = fVar;
        this.f3419b = 100;
        this.f3423g = iVar2;
        this.f3424h = iVar3;
        this.f3425i = vVar;
    }

    public final String toString() {
        switch (this.f3418a) {
            case 1:
                g1.f C = m2.d0.C(this);
                C.d(String.valueOf(this.f3419b), "defaultPort");
                C.b((s1) this.c, "proxyDetector");
                C.b((d2) this.f3420d, "syncContext");
                C.b((t5) this.f3421e, "serviceConfigParser");
                C.b((ScheduledExecutorService) this.f3422f, "scheduledExecutorService");
                C.b((v3.f) this.f3423g, "channelLogger");
                C.b((Executor) this.f3424h, "executor");
                C.b((String) this.f3425i, "overrideAuthority");
                return C.toString();
            default:
                return super.toString();
        }
    }

    public g(Integer num, s1 s1Var, d2 d2Var, t5 t5Var, ScheduledExecutorService scheduledExecutorService, v3.f fVar, Executor executor, String str) {
        this.f3418a = 1;
        m2.d0.j(num, "defaultPort not set");
        this.f3419b = num.intValue();
        m2.d0.j(s1Var, "proxyDetector not set");
        this.c = s1Var;
        m2.d0.j(d2Var, "syncContext not set");
        this.f3420d = d2Var;
        m2.d0.j(t5Var, "serviceConfigParser not set");
        this.f3421e = t5Var;
        this.f3422f = scheduledExecutorService;
        this.f3423g = fVar;
        this.f3424h = executor;
        this.f3425i = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Integer num, s1 s1Var, d2 d2Var, t5 t5Var, ScheduledExecutorService scheduledExecutorService, v3.f fVar, Executor executor, String str, int i5) {
        this(num, s1Var, d2Var, t5Var, scheduledExecutorService, fVar, executor, str);
        this.f3418a = 1;
    }
}
