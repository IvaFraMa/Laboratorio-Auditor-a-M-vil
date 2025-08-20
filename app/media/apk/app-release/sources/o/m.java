package o;

import android.view.WindowInsets;
/* loaded from: classes.dex */
public class m extends o {

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsets.Builder f2179a = a3.j.f();

    @Override // o.o
    public v b() {
        WindowInsets build;
        a();
        build = this.f2179a.build();
        v a6 = v.a(build, null);
        a6.f2191a.j(null);
        return a6;
    }

    @Override // o.o
    public void c(k.b bVar) {
        this.f2179a.setStableInsets(bVar.b());
    }

    @Override // o.o
    public void d(k.b bVar) {
        this.f2179a.setSystemWindowInsets(bVar.b());
    }
}
