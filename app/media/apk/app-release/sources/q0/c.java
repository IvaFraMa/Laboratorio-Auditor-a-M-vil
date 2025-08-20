package q0;

import android.os.SystemClock;
import androidx.lifecycle.l0;
import f1.i;
import f1.p;
import java.util.concurrent.Executor;
import m0.e;
import n0.b0;
import n0.w;
import n0.y;
import o.k;
import o0.j;
import o0.l;
/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: i  reason: collision with root package name */
    public static final l0 f2511i = new l0(new b(0), new a.a());

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, n0.j] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, n0.j] */
    public final p b(l lVar) {
        w wVar;
        ?? obj = new Object();
        obj.c = 0;
        l0.c[] cVarArr = {w0.c.f3344a};
        obj.f2073a = cVarArr;
        obj.f2074b = false;
        obj.f2075d = new k(2, lVar);
        ?? obj2 = new Object();
        obj2.f2075d = obj;
        obj2.f2073a = cVarArr;
        obj2.f2074b = false;
        obj2.c = 0;
        i iVar = new i();
        n0.e eVar = this.f1965h;
        eVar.getClass();
        int i5 = obj2.c;
        final w0.e eVar2 = eVar.f2065m;
        p pVar = iVar.f1234a;
        if (i5 != 0) {
            n0.a aVar = this.f1962e;
            if (!eVar.a()) {
                wVar = null;
            } else {
                j.b().getClass();
                wVar = new w(eVar, i5, aVar, System.currentTimeMillis(), SystemClock.elapsedRealtime());
            }
            if (wVar != null) {
                eVar2.getClass();
                pVar.c(new Executor() { // from class: n0.m
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        eVar2.post(runnable);
                    }
                }, wVar);
            }
        }
        eVar2.sendMessage(eVar2.obtainMessage(4, new y(new b0(obj2, iVar, this.f1964g), eVar.f2061i.get(), this)));
        return pVar;
    }
}
