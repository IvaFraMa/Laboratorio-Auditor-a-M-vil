package androidx.lifecycle;

import android.os.Handler;
/* loaded from: classes.dex */
public final class b0 implements r {

    /* renamed from: i  reason: collision with root package name */
    public static final b0 f253i = new b0();

    /* renamed from: a  reason: collision with root package name */
    public int f254a;

    /* renamed from: b  reason: collision with root package name */
    public int f255b;

    /* renamed from: e  reason: collision with root package name */
    public Handler f257e;
    public boolean c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f256d = true;

    /* renamed from: f  reason: collision with root package name */
    public final t f258f = new t(this);

    /* renamed from: g  reason: collision with root package name */
    public final b.a f259g = new b.a(4, this);

    /* renamed from: h  reason: collision with root package name */
    public final a0 f260h = new a0(this);

    public final void a() {
        int i5 = this.f255b + 1;
        this.f255b = i5;
        if (i5 == 1) {
            if (this.c) {
                this.f258f.e(k.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.f257e;
            h4.i.d(handler);
            handler.removeCallbacks(this.f259g);
        }
    }

    @Override // androidx.lifecycle.r
    public final t e() {
        return this.f258f;
    }
}
