package o;

import android.view.WindowInsets;
/* loaded from: classes.dex */
public class q extends p {

    /* renamed from: k  reason: collision with root package name */
    public k.b f2187k;

    public q(v vVar, WindowInsets windowInsets) {
        super(vVar, windowInsets);
        this.f2187k = null;
    }

    @Override // o.u
    public v b() {
        return v.a(this.c.consumeStableInsets(), null);
    }

    @Override // o.u
    public v c() {
        return v.a(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // o.u
    public final k.b f() {
        if (this.f2187k == null) {
            WindowInsets windowInsets = this.c;
            this.f2187k = k.b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f2187k;
    }

    @Override // o.u
    public boolean h() {
        return this.c.isConsumed();
    }

    @Override // o.u
    public void l(k.b bVar) {
        this.f2187k = bVar;
    }
}
