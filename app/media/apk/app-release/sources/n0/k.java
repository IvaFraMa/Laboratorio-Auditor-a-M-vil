package n0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class k implements z1.a {

    /* renamed from: a  reason: collision with root package name */
    public final Map f2076a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f2077b;

    public k(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                this.f2076a = Collections.synchronizedMap(new WeakHashMap());
                this.f2077b = Collections.synchronizedMap(new WeakHashMap());
                return;
            }
            this.f2076a = new HashMap();
            this.f2077b = new HashMap();
            return;
        }
        this.f2076a = new HashMap();
        this.f2077b = new HashMap();
    }

    @Override // z1.a
    public final void a(w1.e eVar) {
        this.f2076a.put(eVar.f3354a, eVar);
    }

    public final void b(b1.n nVar) {
        Object obj = this.f2077b.get(nVar);
        this.f2077b.remove(nVar);
        this.f2076a.remove(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(boolean r5, com.google.android.gms.common.api.Status r6) {
        /*
            r4 = this;
            java.util.Map r0 = r4.f2076a
            monitor-enter(r0)
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L77
            java.util.Map r2 = r4.f2076a     // Catch: java.lang.Throwable -> L77
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L77
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L77
            java.util.Map r2 = r4.f2077b
            monitor-enter(r2)
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L74
            java.util.Map r3 = r4.f2077b     // Catch: java.lang.Throwable -> L74
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L74
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L74
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L42
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            if (r5 != 0) goto L39
            java.lang.Object r3 = r2.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L39
            goto L1e
        L39:
            java.lang.Object r5 = r2.getKey()
            a2.l.u(r5)
            r5 = 0
            throw r5
        L42:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L4a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r5 != 0) goto L64
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L4a
        L64:
            java.lang.Object r1 = r1.getKey()
            f1.i r1 = (f1.i) r1
            m0.c r2 = new m0.c
            r2.<init>(r6)
            r1.c(r2)
            goto L4a
        L73:
            return
        L74:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L74
            throw r5
        L77:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L77
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.k.c(boolean, com.google.android.gms.common.api.Status):void");
    }

    @Override // z1.a
    public final void f(w1.i iVar) {
        this.f2077b.put(iVar.f3368a, iVar);
    }

    @Override // z1.a
    public final w1.e g(String str) {
        return (w1.e) this.f2076a.get(str);
    }

    @Override // z1.a
    public final w1.i h(String str) {
        return (w1.i) this.f2077b.get(str);
    }
}
