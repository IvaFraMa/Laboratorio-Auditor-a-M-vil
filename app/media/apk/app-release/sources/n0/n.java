package n0;
/* loaded from: classes.dex */
public final class n implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f2078a;

    public n(e eVar) {
        this.f2078a = eVar;
    }

    @Override // n0.b
    public final void a(boolean z5) {
        w0.e eVar = this.f2078a.f2065m;
        eVar.sendMessage(eVar.obtainMessage(1, Boolean.valueOf(z5)));
    }
}
