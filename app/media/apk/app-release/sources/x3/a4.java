package x3;

import java.io.OutputStream;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class a4 extends OutputStream {
    public final ArrayList c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public y3.v f3605d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ d4 f3606e;

    public a4(d4 d4Var) {
        this.f3606e = d4Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i5) {
        y3.v vVar = this.f3605d;
        if (vVar != null && vVar.f4376b > 0) {
            vVar.f4375a.R((byte) i5);
            vVar.f4376b--;
            vVar.c++;
            return;
        }
        write(new byte[]{(byte) i5}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        y3.v vVar = this.f3605d;
        ArrayList arrayList = this.c;
        d4 d4Var = this.f3606e;
        if (vVar == null) {
            d4Var.f3660g.getClass();
            y3.v a6 = l1.b.a(i6);
            this.f3605d = a6;
            arrayList.add(a6);
        }
        while (i6 > 0) {
            int min = Math.min(i6, this.f3605d.f4376b);
            if (min == 0) {
                int max = Math.max(i6, this.f3605d.c * 2);
                d4Var.f3660g.getClass();
                y3.v a7 = l1.b.a(max);
                this.f3605d = a7;
                arrayList.add(a7);
            } else {
                this.f3605d.a(bArr, i5, min);
                i5 += min;
                i6 -= min;
            }
        }
    }
}
