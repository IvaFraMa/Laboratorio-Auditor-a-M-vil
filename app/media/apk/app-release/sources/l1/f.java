package l1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class f implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReference f1911a = new AtomicReference();

    @Override // n0.b
    public final void a(boolean z5) {
        synchronized (h.f1914k) {
            try {
                Iterator it = new ArrayList(h.f1915l.values()).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    if (hVar.f1919e.get()) {
                        hVar.j(z5);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
