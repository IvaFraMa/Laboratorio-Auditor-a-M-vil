package q;

import android.util.Log;
/* loaded from: classes.dex */
public final class f extends q4.h implements p4.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2466d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2467e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f2468f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, int i5, Object obj2) {
        super(0);
        this.f2466d = i5;
        this.f2467e = obj;
        this.f2468f = obj2;
    }

    @Override // p4.a
    public final /* bridge */ /* synthetic */ Object a() {
        g4.i iVar = g4.i.f1357a;
        switch (this.f2466d) {
            case 0:
                b();
                return iVar;
            default:
                b();
                return iVar;
        }
    }

    public final void b() {
        int i5 = this.f2466d;
        Object obj = this.f2467e;
        switch (i5) {
            case 0:
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Animating to start");
                }
                d dVar = (d) obj;
                dVar.getClass();
                dVar.getClass();
                h4.i.d(null);
                throw null;
            default:
                ((e0.a) ((c0.a) obj).f481d).a((n.a) this.f2468f);
                return;
        }
    }
}
