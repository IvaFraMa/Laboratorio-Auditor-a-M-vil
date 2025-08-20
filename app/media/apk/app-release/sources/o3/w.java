package o3;

import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public String f2362a;

    /* renamed from: b  reason: collision with root package name */
    public Map f2363b;
    public b0 c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o3.w] */
    public static w a(ArrayList arrayList) {
        b0 a6;
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f2362a = str;
            obj.f2363b = (Map) arrayList.get(1);
            Object obj2 = arrayList.get(2);
            if (obj2 == null) {
                a6 = null;
            } else {
                a6 = b0.a((ArrayList) obj2);
            }
            if (a6 != null) {
                obj.c = a6;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"metadata\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"path\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(this.f2362a);
        arrayList.add(this.f2363b);
        b0 b0Var = this.c;
        arrayList.add(b0Var == null ? null : b0Var.b());
        return arrayList;
    }
}
