package v3;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class r1 {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f3260d = Logger.getLogger(r1.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static r1 f3261e;

    /* renamed from: a  reason: collision with root package name */
    public String f3262a = "unknown";

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashSet f3263b = new LinkedHashSet();
    public h1.j c = h1.r.f1406i;

    public final synchronized void a(q1 q1Var) {
        m2.d0.d("isAvailable() returned false", q1Var.X());
        this.f3263b.add(q1Var);
    }

    public final q1 b(String str) {
        h1.j jVar;
        if (str == null) {
            return null;
        }
        synchronized (this) {
            jVar = this.c;
        }
        return (q1) ((h1.r) jVar).get(str.toLowerCase(Locale.US));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0010 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void c() {
        /*
            r9 = this;
            monitor-enter(r9)
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L34
            r0.<init>()     // Catch: java.lang.Throwable -> L34
            java.lang.String r1 = "unknown"
            java.util.LinkedHashSet r2 = r9.f3263b     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L34
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
        L10:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L49
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Throwable -> L34
            v3.q1 r4 = (v3.q1) r4     // Catch: java.lang.Throwable -> L34
            r4.getClass()     // Catch: java.lang.Throwable -> L34
            java.lang.String r5 = "dns"
            java.lang.Object r6 = r0.get(r5)     // Catch: java.lang.Throwable -> L34
            v3.q1 r6 = (v3.q1) r6     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto L36
            int r6 = r6.Y()     // Catch: java.lang.Throwable -> L34
            int r7 = r4.Y()     // Catch: java.lang.Throwable -> L34
            if (r6 >= r7) goto L39
            goto L36
        L34:
            r0 = move-exception
            goto L53
        L36:
            r0.put(r5, r4)     // Catch: java.lang.Throwable -> L34
        L39:
            int r5 = r4.Y()     // Catch: java.lang.Throwable -> L34
            if (r3 >= r5) goto L10
            int r1 = r4.Y()     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = "dns"
            r8 = r3
            r3 = r1
            r1 = r8
            goto L10
        L49:
            h1.j r0 = h1.j.a(r0)     // Catch: java.lang.Throwable -> L34
            r9.c = r0     // Catch: java.lang.Throwable -> L34
            r9.f3262a = r1     // Catch: java.lang.Throwable -> L34
            monitor-exit(r9)
            return
        L53:
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.r1.c():void");
    }
}
