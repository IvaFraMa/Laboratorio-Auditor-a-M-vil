package o0;
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2198a;

    @Override // o0.b
    public final void a(l0.a aVar) {
        boolean z5;
        if (aVar.f1884d == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        com.google.android.gms.common.internal.a aVar2 = (com.google.android.gms.common.internal.a) this.f2198a;
        if (z5) {
            aVar2.g(null, aVar2.f607w);
            return;
        }
        c cVar = aVar2.f600o;
        if (cVar != null) {
            ((n0.i) cVar.f2198a).a(aVar);
        }
    }
}
