package q;

import android.content.res.Configuration;
/* loaded from: classes.dex */
public final /* synthetic */ class t implements n.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2497a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v f2498b;

    public /* synthetic */ t(v vVar, int i5) {
        this.f2497a = i5;
        this.f2498b = vVar;
    }

    @Override // n.a
    public final void accept(Object obj) {
        int i5 = this.f2497a;
        v vVar = this.f2498b;
        switch (i5) {
            case 0:
                vVar.getClass();
                vVar.a((Configuration) obj, false);
                return;
            case 1:
                vVar.getClass();
                if (((Integer) obj).intValue() == 80) {
                    vVar.b(false);
                    return;
                }
                return;
            case 2:
                a2.l.u(obj);
                vVar.getClass();
                throw null;
            default:
                a2.l.u(obj);
                vVar.getClass();
                throw null;
        }
    }
}
