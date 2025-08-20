package o3;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2310a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2311b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o3.b0] */
    public static b0 a(ArrayList arrayList) {
        ?? obj = new Object();
        Boolean bool = (Boolean) arrayList.get(0);
        if (bool != null) {
            obj.f2310a = bool;
            Boolean bool2 = (Boolean) arrayList.get(1);
            if (bool2 != null) {
                obj.f2311b = bool2;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"isFromCache\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"hasPendingWrites\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f2310a);
        arrayList.add(this.f2311b);
        return arrayList;
    }
}
