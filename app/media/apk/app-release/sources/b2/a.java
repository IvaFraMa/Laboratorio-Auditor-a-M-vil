package b2;

import a2.r;
import com.google.protobuf.e0;
import m2.g2;
import m2.h2;
/* loaded from: classes.dex */
public final class a extends c {
    @Override // b2.c
    public final h2 d(h2 h2Var) {
        m2.d B;
        if (r.f(h2Var)) {
            m2.e G = h2Var.G();
            e0 e0Var = (e0) G.j(5);
            if (!e0Var.c.equals(G)) {
                e0Var.d();
                e0.e(e0Var.f671d, G);
            }
            B = (m2.d) e0Var;
        } else {
            B = m2.e.B();
        }
        for (h2 h2Var2 : this.f402a) {
            int i5 = 0;
            while (i5 < ((m2.e) B.f671d).A()) {
                if (r.e(((m2.e) B.f671d).z(i5), h2Var2)) {
                    B.d();
                    m2.e.x((m2.e) B.f671d, i5);
                } else {
                    i5++;
                }
            }
        }
        g2 S = h2.S();
        S.f(B);
        return (h2) S.b();
    }
}
