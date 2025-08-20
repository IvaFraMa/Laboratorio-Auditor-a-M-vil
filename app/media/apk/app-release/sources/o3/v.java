package o3;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2360a;

    /* renamed from: b  reason: collision with root package name */
    public List f2361b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o3.v] */
    public static v a(ArrayList arrayList) {
        ?? obj = new Object();
        obj.f2360a = (Boolean) arrayList.get(0);
        obj.f2361b = (List) arrayList.get(1);
        return obj;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f2360a);
        arrayList.add(this.f2361b);
        return arrayList;
    }
}
