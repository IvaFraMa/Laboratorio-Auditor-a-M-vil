package v;

import android.os.Bundle;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import h4.i;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final g f3114a;

    /* renamed from: b  reason: collision with root package name */
    public final e f3115b = new e();
    public boolean c;

    public f(g gVar) {
        this.f3114a = gVar;
    }

    public final void a() {
        g gVar = this.f3114a;
        t e6 = gVar.e();
        if (e6.c == l.f275d) {
            e6.a(new a(gVar));
            final e eVar = this.f3115b;
            eVar.getClass();
            if (!eVar.f3112b) {
                e6.a(new p() { // from class: v.b
                    @Override // androidx.lifecycle.p
                    public final void m(r rVar, k kVar) {
                        i.g(e.this, "this$0");
                    }
                });
                eVar.f3112b = true;
                this.c = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    public final void b(Bundle bundle) {
        boolean z5;
        Bundle bundle2;
        if (!this.c) {
            a();
        }
        t e6 = this.f3114a.e();
        if (e6.c.compareTo(l.f277f) >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            e eVar = this.f3115b;
            if (eVar.f3112b) {
                if (!eVar.f3113d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    eVar.c = bundle2;
                    eVar.f3113d = true;
                    return;
                }
                throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
            }
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + e6.c).toString());
    }
}
