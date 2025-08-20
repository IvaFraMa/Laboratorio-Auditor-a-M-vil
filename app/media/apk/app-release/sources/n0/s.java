package n0;

import java.util.Set;
/* loaded from: classes.dex */
public final class s implements o0.b {

    /* renamed from: a  reason: collision with root package name */
    public final m0.b f2095a;

    /* renamed from: b  reason: collision with root package name */
    public final a f2096b;
    public o0.h c = null;

    /* renamed from: d  reason: collision with root package name */
    public Set f2097d = null;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2098e = false;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f2099f;

    public s(e eVar, com.google.android.gms.common.internal.a aVar, a aVar2) {
        this.f2099f = eVar;
        this.f2095a = aVar;
        this.f2096b = aVar2;
    }

    @Override // o0.b
    public final void a(l0.a aVar) {
        this.f2099f.f2065m.post(new q.o(this, 1, aVar));
    }

    public final void b(l0.a aVar) {
        q qVar = (q) this.f2099f.f2062j.get(this.f2096b);
        if (qVar != null) {
            t0.a.g(qVar.f2092l.f2065m);
            com.google.android.gms.common.internal.a aVar2 = qVar.f2083b;
            String name = aVar2.getClass().getName();
            String valueOf = String.valueOf(aVar);
            aVar2.d("onSignInFailed for " + name + " with " + valueOf);
            qVar.o(aVar, null);
        }
    }
}
