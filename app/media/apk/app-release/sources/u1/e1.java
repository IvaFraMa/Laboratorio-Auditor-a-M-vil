package u1;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class e1 extends q {
    @Override // u1.q
    public final HashMap a(p pVar) {
        boolean z5;
        if (pVar != null) {
            HashMap a6 = super.a(pVar);
            if (a6 != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            z3.d.x("Data in a QueryDocumentSnapshot should be non-null", z5, new Object[0]);
            return a6;
        }
        throw new NullPointerException("Provided serverTimestampBehavior value must not be null.");
    }

    @Override // u1.q
    public final Map b() {
        boolean z5;
        HashMap a6 = a(p.c);
        if (a6 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Data in a QueryDocumentSnapshot should be non-null", z5, new Object[0]);
        return a6;
    }
}
