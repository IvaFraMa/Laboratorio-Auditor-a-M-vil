package i4;

import java.io.Serializable;
import p4.p;
/* loaded from: classes.dex */
public final class k implements j, Serializable {
    public static final k c = new Object();

    @Override // i4.j
    public final Object B(Object obj, p pVar) {
        h4.i.g(pVar, "operation");
        return obj;
    }

    @Override // i4.j
    public final j d(i iVar) {
        h4.i.g(iVar, "key");
        return this;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // i4.j
    public final h p(i iVar) {
        h4.i.g(iVar, "key");
        return null;
    }

    @Override // i4.j
    public final j q(j jVar) {
        h4.i.g(jVar, "context");
        return jVar;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
