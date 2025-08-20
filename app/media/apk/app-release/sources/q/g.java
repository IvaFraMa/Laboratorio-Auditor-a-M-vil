package q;

import android.view.View;
import java.util.Collection;
import java.util.Map;
/* loaded from: classes.dex */
public final class g extends q4.h implements p4.l {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2469d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2470e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i5, Object obj) {
        super(1);
        this.f2469d = i5;
        this.f2470e = obj;
    }

    @Override // p4.l
    public final Object h(Object obj) {
        Object obj2;
        int i5 = this.f2469d;
        Object obj3 = this.f2470e;
        switch (i5) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                h4.i.g(entry, "entry");
                int i6 = o.i.f2168a;
                return Boolean.valueOf(h4.m.H((Collection) obj3, o.g.k((View) entry.getValue())));
            case 1:
                if (obj == ((h4.a) obj3)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 2:
                Throwable th = (Throwable) obj;
                g4.i iVar = g4.i.f1357a;
                ((x4.e) ((x4.d) obj3)).j(iVar);
                return iVar;
            default:
                Throwable th2 = (Throwable) obj;
                Object obj4 = null;
                try {
                    Throwable th3 = (Throwable) ((p4.l) obj3).h(th2);
                    boolean b6 = h4.i.b(th2.getMessage(), th3.getMessage());
                    obj2 = th3;
                    if (!b6) {
                        boolean b7 = h4.i.b(th3.getMessage(), th2.toString());
                        obj2 = th3;
                        if (!b7) {
                            obj2 = null;
                        }
                    }
                } catch (Throwable th4) {
                    obj2 = t0.a.t(th4);
                }
                if (!(obj2 instanceof g4.d)) {
                    obj4 = obj2;
                }
                return (Throwable) obj4;
        }
    }
}
