package d2;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public int f912a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f913b = new HashMap();
    public boolean c = true;

    /* renamed from: d  reason: collision with root package name */
    public com.google.protobuf.n f914d = com.google.protobuf.n.f712d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f915e = false;

    public final e0 a() {
        r1.g gVar = a2.i.f39e;
        r1.g gVar2 = gVar;
        r1.g gVar3 = gVar2;
        r1.g gVar4 = gVar3;
        for (Map.Entry entry : this.f913b.entrySet()) {
            a2.i iVar = (a2.i) entry.getKey();
            x1.j jVar = (x1.j) entry.getValue();
            int ordinal = jVar.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        gVar3 = gVar3.f(iVar);
                    } else {
                        z3.d.q("Encountered invalid change type: %s", jVar);
                        throw null;
                    }
                } else {
                    gVar2 = gVar2.f(iVar);
                }
            } else {
                gVar4 = gVar4.f(iVar);
            }
        }
        return new e0(this.f914d, this.f915e, gVar2, gVar3, gVar4);
    }
}
