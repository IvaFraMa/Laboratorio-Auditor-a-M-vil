package x3;

import java.io.IOException;
/* loaded from: classes.dex */
public abstract class s0 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3997d;

    public /* synthetic */ s0(int i5, Object obj) {
        this.c = i5;
        this.f3997d = obj;
    }

    public abstract void a();

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        Object obj = this.f3997d;
        switch (i5) {
            case 0:
                v3.x xVar = (v3.x) obj;
                v3.x a6 = xVar.a();
                try {
                    b();
                    return;
                } finally {
                    xVar.c(a6);
                }
            default:
                try {
                    if (((y3.c) obj).f4276k != null) {
                        a();
                        return;
                    }
                    throw new IOException("Unable to perform write due to unavailable sink.");
                } catch (Exception e6) {
                    ((y3.o) ((y3.c) obj).f4271f).r(e6);
                    return;
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(y3.c cVar) {
        this(1, cVar);
        this.c = 1;
    }
}
