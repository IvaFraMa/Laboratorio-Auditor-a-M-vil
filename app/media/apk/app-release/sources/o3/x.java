package o3;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2364a;

    /* renamed from: b  reason: collision with root package name */
    public String f2365b;
    public Boolean c;

    /* renamed from: d  reason: collision with root package name */
    public Long f2366d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f2367e;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o3.x] */
    public static x a(ArrayList arrayList) {
        long longValue;
        Long valueOf;
        ?? obj = new Object();
        obj.f2364a = (Boolean) arrayList.get(0);
        obj.f2365b = (String) arrayList.get(1);
        obj.c = (Boolean) arrayList.get(2);
        Object obj2 = arrayList.get(3);
        if (obj2 == null) {
            valueOf = null;
        } else {
            if (obj2 instanceof Integer) {
                longValue = ((Integer) obj2).intValue();
            } else {
                longValue = ((Long) obj2).longValue();
            }
            valueOf = Long.valueOf(longValue);
        }
        obj.f2366d = valueOf;
        Boolean bool = (Boolean) arrayList.get(4);
        if (bool != null) {
            obj.f2367e = bool;
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"ignoreUndefinedProperties\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f2364a);
        arrayList.add(this.f2365b);
        arrayList.add(this.c);
        arrayList.add(this.f2366d);
        arrayList.add(this.f2367e);
        return arrayList;
    }
}
