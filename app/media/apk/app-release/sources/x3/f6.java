package x3;

import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class f6 {

    /* renamed from: a  reason: collision with root package name */
    public final m2.d0[] f3715a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f3716b = new AtomicBoolean(false);

    static {
        new f6(new m2.d0[0]);
    }

    public f6(m2.d0[] d0VarArr) {
        this.f3715a = d0VarArr;
    }

    public final void a(long j5) {
        for (m2.d0 d0Var : this.f3715a) {
            d0Var.t(j5);
        }
    }
}
