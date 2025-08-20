package q;

import android.os.Bundle;
import androidx.lifecycle.g0;
import androidx.lifecycle.h0;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class p implements androidx.lifecycle.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2481a = 2;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2482b;

    public p(g0 g0Var) {
        this.f2482b = g0Var;
    }

    @Override // androidx.lifecycle.p
    public final void m(androidx.lifecycle.r rVar, androidx.lifecycle.k kVar) {
        int i5 = this.f2481a;
        Object obj = this.f2482b;
        switch (i5) {
            case 0:
                if (kVar == androidx.lifecycle.k.ON_STOP) {
                    ((r) obj).getClass();
                    return;
                }
                return;
            case 1:
                new HashMap();
                androidx.lifecycle.g[] gVarArr = (androidx.lifecycle.g[]) obj;
                if (gVarArr.length <= 0) {
                    if (gVarArr.length <= 0) {
                        return;
                    }
                    androidx.lifecycle.g gVar = gVarArr[0];
                    throw null;
                }
                androidx.lifecycle.g gVar2 = gVarArr[0];
                throw null;
            case 2:
                if (kVar == androidx.lifecycle.k.ON_CREATE) {
                    rVar.e().b(this);
                    g0 g0Var = (g0) obj;
                    if (!g0Var.f271b) {
                        Bundle a6 = g0Var.f270a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                        Bundle bundle = new Bundle();
                        Bundle bundle2 = g0Var.c;
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        if (a6 != null) {
                            bundle.putAll(a6);
                        }
                        g0Var.c = bundle;
                        g0Var.f271b = true;
                        h0 h0Var = (h0) g0Var.f272d.a();
                        return;
                    }
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + kVar).toString());
            default:
                a2.l.u(obj);
                throw null;
        }
    }

    public p(androidx.lifecycle.g[] gVarArr) {
        this.f2482b = gVarArr;
    }
}
