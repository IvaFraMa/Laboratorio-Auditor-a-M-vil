package c0;

import a5.b;
import a5.c;
import android.app.Activity;
import c5.r;
import d0.l;
import d0.n;
import d0.s;
import d5.d;
import f.e;
import h4.i;
import i4.k;
import x4.c0;
import x4.t;
import x4.z0;
/* loaded from: classes.dex */
public final class a implements l {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f480b;
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f481d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(a aVar) {
        this(aVar, new e(3));
        this.f480b = 0;
    }

    public final c a(Activity activity) {
        switch (this.f480b) {
            case 0:
                return ((a) ((l) this.c)).a(activity);
            default:
                n nVar = new n(this, activity, null);
                k kVar = k.c;
                b bVar = new b(nVar, kVar, -2, 1);
                d dVar = c0.f4176a;
                z0 z0Var = r.f559a;
                if (z0Var.p(t.f4215d) == null) {
                    if (!i.b(z0Var, kVar)) {
                        return bVar.d(z0Var, -3, 1);
                    }
                    return bVar;
                }
                throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + z0Var).toString());
        }
    }

    public a(a aVar, e eVar) {
        this.f480b = 0;
        this.c = aVar;
        this.f481d = eVar;
    }

    public a(e0.a aVar) {
        s sVar = s.f862b;
        this.f480b = 1;
        this.c = sVar;
        this.f481d = aVar;
    }
}
