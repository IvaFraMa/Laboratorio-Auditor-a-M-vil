package c5;

import x4.f1;
/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: a  reason: collision with root package name */
    public static final g1.d f525a = new g1.d("NO_THREAD_ELEMENTS", 2);

    /* renamed from: b  reason: collision with root package name */
    public static final a0 f526b = a0.f520e;
    public static final a0 c = a0.f521f;

    /* renamed from: d  reason: collision with root package name */
    public static final a0 f527d = a0.f522g;

    public static final void a(i4.j jVar, Object obj) {
        if (obj == f525a) {
            return;
        }
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            f1[] f1VarArr = d0Var.f532b;
            int length = f1VarArr.length - 1;
            if (length < 0) {
                return;
            }
            f1 f1Var = f1VarArr[length];
            h4.i.d(null);
            Object obj2 = d0Var.f531a[length];
            throw null;
        }
        Object B = jVar.B(null, c);
        h4.i.e(B, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        a2.l.u(B);
        throw null;
    }

    public static final Object b(i4.j jVar) {
        Object B = jVar.B(0, f526b);
        h4.i.d(B);
        return B;
    }

    public static final Object c(i4.j jVar, Object obj) {
        if (obj == null) {
            obj = b(jVar);
        }
        if (obj == 0) {
            return f525a;
        }
        if (obj instanceof Integer) {
            return jVar.B(new d0(jVar, ((Number) obj).intValue()), f527d);
        }
        a2.l.u(obj);
        throw null;
    }
}
