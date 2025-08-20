package androidx.lifecycle;

import java.math.BigInteger;
/* loaded from: classes.dex */
public final class f0 extends q4.h implements p4.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f268d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f269e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(int i5, Object obj) {
        super(0);
        this.f268d = i5;
        this.f269e = obj;
    }

    @Override // p4.a
    public final Object a() {
        s.b bVar;
        int i5 = this.f268d;
        Object obj = this.f269e;
        switch (i5) {
            case 0:
                m0 m0Var = (m0) obj;
                h4.i.g(m0Var, "<this>");
                a.a aVar = new a.a(0);
                m2.d0 c = m0Var.c();
                if (m0Var instanceof h) {
                    bVar = ((h) m0Var).a();
                } else {
                    bVar = s.a.f2633b;
                }
                return (h0) new l0(c, aVar, bVar).M(h0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
            default:
                a0.j jVar = (a0.j) obj;
                return BigInteger.valueOf(jVar.c).shiftLeft(32).or(BigInteger.valueOf(jVar.f19d)).shiftLeft(32).or(BigInteger.valueOf(jVar.f20e));
        }
    }
}
