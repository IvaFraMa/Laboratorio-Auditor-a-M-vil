package n0;

import android.content.Context;
import android.os.Handler;
import java.util.Set;
/* loaded from: classes.dex */
public final class a0 extends e1.c implements m0.f, m0.g {

    /* renamed from: h  reason: collision with root package name */
    public static final q0.b f2035h = d1.b.f864a;

    /* renamed from: a  reason: collision with root package name */
    public final Context f2036a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f2037b;
    public final q0.b c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f2038d;

    /* renamed from: e  reason: collision with root package name */
    public final o0.e f2039e;

    /* renamed from: f  reason: collision with root package name */
    public d1.c f2040f;

    /* renamed from: g  reason: collision with root package name */
    public s f2041g;

    public a0(Context context, w0.e eVar, o0.e eVar2) {
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f2036a = context;
        this.f2037b = eVar;
        this.f2039e = eVar2;
        this.f2038d = eVar2.f2211b;
        this.c = f2035h;
    }

    @Override // n0.i
    public final void a(l0.a aVar) {
        this.f2041g.b(aVar);
    }

    @Override // n0.d
    public final void b(int i5) {
        this.f2040f.c();
    }

    @Override // n0.d
    public final void c() {
        this.f2040f.f(this);
    }
}
