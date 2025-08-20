package b;

import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.k;
import androidx.lifecycle.l0;
import androidx.lifecycle.t;
import d0.o;
import d2.c0;
import e2.f;
import e2.g;
import e2.s;
import f1.h;
import h4.i;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import m2.a2;
import m2.h2;
import q.r;
import q.y;
import s3.h1;
import x1.q0;
import x1.r0;
import x3.k4;
import x3.r5;
import x3.s5;
import x3.v;
import x3.v0;
import z1.b1;
import z1.g0;
import z1.j;
import z1.w;
import z1.w0;
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f303d;

    public /* synthetic */ a(int i5, Object obj) {
        this.c = i5;
        this.f303d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        int i5 = this.c;
        Object obj = this.f303d;
        switch (i5) {
            case 0:
                b.a((b) obj);
                return;
            case 1:
            default:
                s5 s5Var = ((r5) obj).f3996b;
                ((v) s5Var.f4025e).a(new v0(12, s5Var));
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                i.g(arrayList, "$transitioningViews");
                y.a(4, arrayList);
                return;
            case 3:
                r rVar = (r) obj;
                rVar.getClass();
                Bundle bundle = rVar.f2487b;
                throw null;
            case 4:
                b0 b0Var = (b0) obj;
                b0 b0Var2 = b0.f253i;
                i.g(b0Var, "this$0");
                int i6 = b0Var.f255b;
                t tVar = b0Var.f258f;
                if (i6 == 0) {
                    b0Var.c = true;
                    tVar.e(k.ON_PAUSE);
                }
                if (b0Var.f254a == 0 && b0Var.c) {
                    tVar.e(k.ON_STOP);
                    b0Var.f256d = true;
                    return;
                }
                return;
            case 5:
                n.a aVar = (n.a) obj;
                i.g(aVar, "$callback");
                aVar.accept(new o(h4.o.c));
                return;
            case 6:
                r0 r0Var = (r0) obj;
                d2.b0 b0Var3 = (d2.b0) r0Var.c;
                b0Var3.getClass();
                q0 q0Var = new q0(b0Var3.f871d);
                ((h) ((e2.o) r0Var.f3519d).apply(q0Var)).c(((g) r0Var.f3518b).f1075a, new p1.r(r0Var, 3, q0Var));
                return;
            case 7:
                l0 l0Var = (l0) obj;
                z1.g gVar = (z1.g) l0Var.c;
                gVar.getClass();
                z3.d.p(1, "IndexBackfiller", "Documents written: %s", Integer.valueOf(((Integer) gVar.f4475b.n("Backfill Indexes", new p1.a(5, gVar))).intValue()));
                l0Var.f280a = ((g) l0Var.f281b).b(f.f1073l, z1.g.f4473g, new a(7, l0Var));
                return;
            case 8:
                z1.v vVar = (z1.v) obj;
                z1.r rVar2 = (z1.r) vVar.c;
                rVar2.getClass();
                w wVar = (w) rVar2.f4534a.n("Collect garbage", new p1.r(rVar2, 4, (z1.y) vVar.f4572e));
                vVar.f4569a = true;
                vVar.g();
                return;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                o.k kVar = (o.k) obj;
                kVar.getClass();
                Boolean[] boolArr = {Boolean.FALSE};
                ((b1) kVar.f2173b).x("SELECT migration_name FROM data_migrations").L(new z1.b0(3, boolArr));
                if (boolArr[0].booleanValue()) {
                    HashSet hashSet = new HashSet();
                    ((b1) kVar.f2173b).x("SELECT DISTINCT uid FROM mutation_queues").L(new z1.b0(4, hashSet));
                    l0 l0Var2 = ((b1) kVar.f2173b).f4432h;
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        v1.f fVar = new v1.f((String) it.next());
                        b1 b1Var = (b1) kVar.f2173b;
                        g0 h5 = b1Var.h(fVar, b1Var.g(fVar));
                        HashSet hashSet2 = new HashSet();
                        Iterator it2 = ((ArrayList) ((r0) h5).i()).iterator();
                        while (it2.hasNext()) {
                            hashSet2.addAll(((b2.i) it2.next()).b());
                        }
                        new j(l0Var2, h5, ((b1) kVar.f2173b).e(fVar), ((b1) kVar.f2173b).g(fVar)).g(l0Var2.w(hashSet2));
                    }
                    ((b1) kVar.f2173b).w("DELETE FROM data_migrations WHERE migration_name = ?", "BUILD_OVERLAYS");
                    return;
                }
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                d2.b bVar = (d2.b) obj;
                z3.d.p(1, ((d2.c) bVar.f868d).getClass().getSimpleName(), "(%x) Stream is open", Integer.valueOf(System.identityHashCode((d2.c) bVar.f868d)));
                d2.c cVar = (d2.c) bVar.f868d;
                cVar.f892i = c0.f898e;
                cVar.f896m.a();
                if (cVar.f885a == null) {
                    cVar.f885a = cVar.f889f.b(cVar.f891h, d2.c.f882q, new d2.a(cVar, 1));
                    return;
                }
                return;
            case 11:
                d2.w wVar2 = (d2.w) obj;
                wVar2.c = null;
                if (wVar2.f991a == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Timer should be canceled if we transitioned to a different state.", z5, new Object[0]);
                wVar2.a(String.format(Locale.ENGLISH, "Backend didn't respond within %d seconds\n", 10));
                wVar2.b(3);
                return;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                Throwable th = (Throwable) obj;
                if (th instanceof OutOfMemoryError) {
                    OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (25.1.3) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
                    outOfMemoryError.initCause(th);
                    throw outOfMemoryError;
                }
                throw new RuntimeException("Internal error in Cloud Firestore (25.1.3).", th);
            case 13:
                w0 w0Var = (w0) obj;
                ((g) w0Var.f4579f).d();
                if (((ScheduledFuture) w0Var.f4578e) != null) {
                    w0Var.h();
                    ((Runnable) w0Var.f4577d).run();
                    return;
                }
                return;
            case 14:
                RuntimeException runtimeException = (RuntimeException) obj;
                o.c cVar2 = s.f1098a;
                throw runtimeException;
            case 15:
                int i7 = q2.h.f2565d;
                ((q2.h) obj).sendEmptyMessage(1);
                return;
            case 16:
                ((FlutterJNI) ((e3.b) obj).f1103b.f1109e).prefetchDefaultFontManager();
                return;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                ((io.flutter.plugin.platform.o) obj).g(false);
                return;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                ((j3.g) obj).c(null);
                return;
            case 19:
                v vVar2 = (v) obj;
                h1 h1Var = vVar2.f4075e;
                if (h1Var != null && h1Var.d()) {
                    vVar2.f4075e.a();
                }
                vVar2.f4074d = null;
                return;
            case 20:
                ((k4) obj).e();
                return;
        }
    }
}
