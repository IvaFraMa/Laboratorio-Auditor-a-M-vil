package d2;
/* loaded from: classes.dex */
public final class p extends v3.f0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v3.g[] f968a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f1.h f969b;
    public final /* synthetic */ r c;

    public p(r rVar, v3.g[] gVarArr, f1.h hVar) {
        this.c = rVar;
        this.f968a = gVarArr;
        this.f969b = hVar;
    }

    @Override // v3.f0, v3.g
    public final void b() {
        if (this.f968a[0] == null) {
            this.f969b.e(this.c.f976a.f1075a, new o.c(12));
            return;
        }
        super.b();
    }

    @Override // v3.f0
    public final v3.g f() {
        v3.g[] gVarArr = this.f968a;
        z3.d.x("ClientCall used before onOpen() callback", gVarArr[0] != null, new Object[0]);
        return gVarArr[0];
    }
}
