package x1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: g  reason: collision with root package name */
    public static final ThreadPoolExecutor f3506g;

    /* renamed from: a  reason: collision with root package name */
    public final d2.l f3507a;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3509d;

    /* renamed from: e  reason: collision with root package name */
    public u1.j0 f3510e;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3508b = new HashMap();
    public final ArrayList c = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f3511f = new HashSet();

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f3506g = threadPoolExecutor;
    }

    public q0(d2.l lVar) {
        this.f3507a = lVar;
    }

    public final b2.m a(a2.i iVar) {
        a2.q qVar = (a2.q) this.f3508b.get(iVar);
        if (!this.f3511f.contains(iVar) && qVar != null) {
            if (qVar.equals(a2.q.f52d)) {
                return b2.m.a(false);
            }
            return new b2.m(qVar, null);
        }
        return b2.m.c;
    }

    public final b2.m b(a2.i iVar) {
        a2.q qVar = (a2.q) this.f3508b.get(iVar);
        if (!this.f3511f.contains(iVar) && qVar != null) {
            if (!qVar.equals(a2.q.f52d)) {
                return new b2.m(qVar, null);
            }
            throw new u1.j0("Can't update a document that doesn't exist.", u1.i0.f3034g);
        }
        return b2.m.a(true);
    }
}
