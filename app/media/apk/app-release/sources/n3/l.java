package n3;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public String f2142a;

    /* renamed from: b  reason: collision with root package name */
    public String f2143b;
    public String c;

    /* renamed from: d  reason: collision with root package name */
    public String f2144d;

    /* renamed from: e  reason: collision with root package name */
    public String f2145e;

    /* renamed from: f  reason: collision with root package name */
    public String f2146f;

    /* renamed from: g  reason: collision with root package name */
    public String f2147g;

    /* renamed from: h  reason: collision with root package name */
    public String f2148h;

    /* renamed from: i  reason: collision with root package name */
    public String f2149i;

    /* renamed from: j  reason: collision with root package name */
    public String f2150j;

    /* renamed from: k  reason: collision with root package name */
    public String f2151k;

    /* renamed from: l  reason: collision with root package name */
    public String f2152l;

    /* renamed from: m  reason: collision with root package name */
    public String f2153m;

    /* renamed from: n  reason: collision with root package name */
    public String f2154n;

    /* JADX WARN: Type inference failed for: r0v0, types: [n3.l, java.lang.Object] */
    public static l a(ArrayList arrayList) {
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f2142a = str;
            String str2 = (String) arrayList.get(1);
            if (str2 != null) {
                obj.f2143b = str2;
                String str3 = (String) arrayList.get(2);
                if (str3 != null) {
                    obj.c = str3;
                    String str4 = (String) arrayList.get(3);
                    if (str4 != null) {
                        obj.f2144d = str4;
                        obj.f2145e = (String) arrayList.get(4);
                        obj.f2146f = (String) arrayList.get(5);
                        obj.f2147g = (String) arrayList.get(6);
                        obj.f2148h = (String) arrayList.get(7);
                        obj.f2149i = (String) arrayList.get(8);
                        obj.f2150j = (String) arrayList.get(9);
                        obj.f2151k = (String) arrayList.get(10);
                        obj.f2152l = (String) arrayList.get(11);
                        obj.f2153m = (String) arrayList.get(12);
                        obj.f2154n = (String) arrayList.get(13);
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"projectId\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(this.f2142a);
        arrayList.add(this.f2143b);
        arrayList.add(this.c);
        arrayList.add(this.f2144d);
        arrayList.add(this.f2145e);
        arrayList.add(this.f2146f);
        arrayList.add(this.f2147g);
        arrayList.add(this.f2148h);
        arrayList.add(this.f2149i);
        arrayList.add(this.f2150j);
        arrayList.add(this.f2151k);
        arrayList.add(this.f2152l);
        arrayList.add(this.f2153m);
        arrayList.add(this.f2154n);
        return arrayList;
    }
}
