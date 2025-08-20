package t;

import a2.l;
import androidx.lifecycle.i0;
import g.m;
/* loaded from: classes.dex */
public final class a extends i0 {

    /* renamed from: a  reason: collision with root package name */
    public final m f2908a;

    /* JADX WARN: Type inference failed for: r0v0, types: [g.m, java.lang.Object] */
    public a() {
        int i5;
        ?? obj = new Object();
        int i6 = 4;
        while (true) {
            i5 = 40;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (40 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 4;
        obj.c = new int[i8];
        obj.f1316d = new Object[i8];
        this.f2908a = obj;
    }

    @Override // androidx.lifecycle.i0
    public final void a() {
        m mVar = this.f2908a;
        int i5 = mVar.f1317e;
        if (i5 <= 0) {
            Object[] objArr = mVar.f1316d;
            for (int i6 = 0; i6 < i5; i6++) {
                objArr[i6] = null;
            }
            mVar.f1317e = 0;
            return;
        }
        l.u(mVar.f1316d[0]);
        throw null;
    }
}
