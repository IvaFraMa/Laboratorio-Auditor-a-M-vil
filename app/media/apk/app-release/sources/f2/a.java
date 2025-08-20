package f2;

import android.content.Context;
import android.os.Build;
import d2.s;
import java.util.Set;
import java.util.concurrent.Executor;
import m.i;
import x4.x;
/* loaded from: classes.dex */
public final class a implements c, d {

    /* renamed from: a  reason: collision with root package name */
    public final g2.c f1255a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f1256b;
    public final g2.c c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f1257d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f1258e;

    public a(Context context, String str, Set set, g2.c cVar, Executor executor) {
        this.f1255a = new l1.d(context, str);
        this.f1257d = set;
        this.f1258e = executor;
        this.c = cVar;
        this.f1256b = context;
    }

    public final void a() {
        boolean z5;
        if (this.f1257d.size() <= 0) {
            x.q(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = i.a(this.f1256b);
        } else {
            z5 = true;
        }
        if (!z5) {
            x.q(null);
            return;
        }
        x.b(this.f1258e, new s(1, this));
    }
}
