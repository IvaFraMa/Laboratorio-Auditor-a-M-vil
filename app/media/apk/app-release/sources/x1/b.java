package x1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3397a;

    public b(int i5) {
        if (i5 != 1) {
            this.f3397a = new ArrayList();
        } else {
            this.f3397a = new ArrayList(20);
        }
    }

    public final synchronized void a(Runnable runnable) {
        this.f3397a.add(runnable);
    }
}
