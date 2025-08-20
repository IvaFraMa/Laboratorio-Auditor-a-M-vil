package androidx.lifecycle;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public l f283a;

    /* renamed from: b  reason: collision with root package name */
    public p f284b;

    public final void a(r rVar, k kVar) {
        l a6 = kVar.a();
        l lVar = this.f283a;
        h4.i.g(lVar, "state1");
        if (a6.compareTo(lVar) < 0) {
            lVar = a6;
        }
        this.f283a = lVar;
        this.f284b.m(rVar, kVar);
        this.f283a = a6;
    }
}
