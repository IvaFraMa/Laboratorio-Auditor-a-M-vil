package z1;

import android.database.Cursor;
import android.util.SparseArray;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
/* loaded from: classes.dex */
public final /* synthetic */ class r0 implements e2.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4547b;
    public final /* synthetic */ Object c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4548d;

    public /* synthetic */ r0(Object obj, Object obj2, Object obj3, int i5) {
        this.f4546a = i5;
        this.f4547b = obj;
        this.c = obj2;
        this.f4548d = obj3;
    }

    @Override // e2.i
    public final void accept(Object obj) {
        int i5 = this.f4546a;
        Object obj2 = this.f4548d;
        Object obj3 = this.c;
        Object obj4 = this.f4547b;
        switch (i5) {
            case 0:
                Cursor cursor = (Cursor) obj;
                ((SortedSet) obj4).add(new y1.a(((a2.a) obj3).f25a, (a2.i) obj2, cursor.getBlob(0), cursor.getBlob(1)));
                return;
            case 1:
                x1.r0 r0Var = (x1.r0) obj4;
                Set set = (Set) obj3;
                List list = (List) obj2;
                Cursor cursor2 = (Cursor) obj;
                r0Var.getClass();
                int i6 = cursor2.getInt(0);
                if (!set.contains(Integer.valueOf(i6))) {
                    set.add(Integer.valueOf(i6));
                    list.add(r0Var.m(i6, cursor2.getBlob(1)));
                    return;
                }
                return;
            case 2:
                ((androidx.lifecycle.l0) obj4).U((e2.h) obj3, (Map) obj2, (Cursor) obj, null);
                return;
            case 3:
                g1 g1Var = (g1) obj4;
                x1.o0 o0Var = (x1.o0) obj3;
                l0.j jVar = (l0.j) obj2;
                g1Var.getClass();
                try {
                    j1 w5 = g1Var.f4479b.w(c2.g.M(((Cursor) obj).getBlob(0)));
                    if (o0Var.equals(w5.f4493a)) {
                        jVar.f1897b = w5;
                        return;
                    }
                    return;
                } catch (com.google.protobuf.q0 e6) {
                    z3.d.q("TargetData failed to parse: %s", e6);
                    throw null;
                }
            default:
                g1 g1Var2 = (g1) obj4;
                int[] iArr = (int[]) obj2;
                g1Var2.getClass();
                int i7 = ((Cursor) obj).getInt(0);
                if (((SparseArray) obj3).get(i7) == null) {
                    g1Var2.h(i7);
                    g1Var2.f4478a.w("DELETE FROM targets WHERE target_id = ?", Integer.valueOf(i7));
                    g1Var2.f4482f--;
                    iArr[0] = iArr[0] + 1;
                    return;
                }
                return;
        }
    }
}
