package b5;

import a5.g;
import a5.i;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public b[] f468a;

    /* renamed from: b  reason: collision with root package name */
    public int f469b;
    public int c;

    public final void c(i iVar) {
        synchronized (this) {
            try {
                int i5 = this.f469b - 1;
                this.f469b = i5;
                if (i5 == 0) {
                    this.c = 0;
                }
                h4.i.e(iVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                g gVar = (g) this;
                i.f230a.set(iVar, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
