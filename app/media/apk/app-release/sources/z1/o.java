package z1;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4517d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f4518e;

    public /* synthetic */ o(int i5, int i6, Object obj) {
        this.c = i6;
        this.f4518e = obj;
        this.f4517d = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        q.w wVar;
        List asList;
        int i5 = this.c;
        int i6 = this.f4517d;
        Object obj = this.f4518e;
        switch (i5) {
            case 0:
                r rVar = (r) obj;
                SparseArray sparseArray = rVar.f4543k;
                j1 j1Var = (j1) sparseArray.get(i6);
                if (j1Var != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Tried to release nonexistent target: %s", z5, Integer.valueOf(i6));
                Iterator it = rVar.f4540h.E(i6).iterator();
                while (true) {
                    r1.f fVar = (r1.f) it;
                    boolean hasNext = fVar.hasNext();
                    v0.g gVar = rVar.f4534a;
                    if (hasNext) {
                        gVar.j().l((a2.i) fVar.next());
                    } else {
                        gVar.j().k(j1Var);
                        sparseArray.remove(i6);
                        rVar.f4544l.remove(j1Var.f4493a);
                        return;
                    }
                }
            default:
                int i7 = i6 & 4;
                io.flutter.plugin.platform.f fVar2 = ((io.flutter.plugin.platform.e) obj).f1649b;
                if (i7 == 0) {
                    wVar = (q.w) fVar2.f1651b.f280a;
                    asList = Arrays.asList(Boolean.TRUE);
                } else {
                    wVar = (q.w) fVar2.f1651b.f280a;
                    asList = Arrays.asList(Boolean.FALSE);
                }
                wVar.d("SystemChrome.systemUIChange", asList, null);
                return;
        }
    }
}
