package u1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class i1 {
    public static final i1 c = new i1(false, null);

    /* renamed from: d  reason: collision with root package name */
    public static final i1 f3043d = new i1(true, null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3044a;

    /* renamed from: b  reason: collision with root package name */
    public final b2.f f3045b;

    public i1(boolean z5, b2.f fVar) {
        z3.d.i("Cannot specify a fieldMask for non-merge sets()", fVar == null || z5, new Object[0]);
        this.f3044a = z5;
        this.f3045b = fVar;
    }

    public static i1 a(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((t) it.next()).f3089a);
        }
        return new i1(true, new b2.f(hashSet));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i1.class != obj.getClass()) {
            return false;
        }
        i1 i1Var = (i1) obj;
        if (this.f3044a != i1Var.f3044a) {
            return false;
        }
        b2.f fVar = i1Var.f3045b;
        b2.f fVar2 = this.f3045b;
        return fVar2 != null ? fVar2.equals(fVar) : fVar == null;
    }

    public final int hashCode() {
        int i5;
        int i6 = (this.f3044a ? 1 : 0) * 31;
        b2.f fVar = this.f3045b;
        if (fVar != null) {
            i5 = fVar.f406a.hashCode();
        } else {
            i5 = 0;
        }
        return i6 + i5;
    }
}
