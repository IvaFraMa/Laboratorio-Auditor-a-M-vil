package k4;

import h4.i;
import q4.n;
/* loaded from: classes.dex */
public abstract class g extends c implements q4.f {

    /* renamed from: f  reason: collision with root package name */
    public final int f1882f;

    public g(i4.e eVar) {
        super(eVar);
        this.f1882f = 2;
    }

    @Override // q4.f
    public final int d() {
        return this.f1882f;
    }

    @Override // k4.a
    public final String toString() {
        if (this.c == null) {
            n.f2598a.getClass();
            String obj = getClass().getGenericInterfaces()[0].toString();
            if (obj.startsWith("kotlin.jvm.functions.")) {
                obj = obj.substring(21);
            }
            i.f(obj, "renderLambdaToString(...)");
            return obj;
        }
        return super.toString();
    }
}
