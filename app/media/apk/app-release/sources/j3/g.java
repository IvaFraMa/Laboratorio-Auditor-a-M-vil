package j3;

import androidx.lifecycle.l0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f1836a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l0 f1837b;

    public g(l0 l0Var) {
        this.f1837b = l0Var;
    }

    public final void a() {
        if (!this.f1836a.getAndSet(true)) {
            l0 l0Var = this.f1837b;
            if (((AtomicReference) l0Var.f281b).get() == this) {
                Object obj = l0Var.c;
                ((i) obj).f1838a.g(((i) obj).f1839b, null);
            }
        }
    }

    public final void b(String str, HashMap hashMap) {
        if (!this.f1836a.get()) {
            l0 l0Var = this.f1837b;
            if (((AtomicReference) l0Var.f281b).get() == this) {
                i iVar = (i) l0Var.c;
                iVar.f1838a.g(iVar.f1839b, iVar.c.h("firebase_firestore", str, hashMap));
            }
        }
    }

    public final void c(Object obj) {
        if (!this.f1836a.get()) {
            l0 l0Var = this.f1837b;
            if (((AtomicReference) l0Var.f281b).get() == this) {
                Object obj2 = l0Var.c;
                ((i) obj2).f1838a.g(((i) obj2).f1839b, ((i) obj2).c.d(obj));
            }
        }
    }
}
