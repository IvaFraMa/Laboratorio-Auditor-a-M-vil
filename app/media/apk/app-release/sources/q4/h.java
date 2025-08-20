package q4;

import java.io.Serializable;
/* loaded from: classes.dex */
public abstract class h implements f, Serializable {
    public final int c;

    public h(int i5) {
        this.c = i5;
    }

    @Override // q4.f
    public final int d() {
        return this.c;
    }

    public final String toString() {
        n.f2598a.getClass();
        String obj = getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            obj = obj.substring(21);
        }
        h4.i.f(obj, "renderLambdaToString(...)");
        return obj;
    }
}
