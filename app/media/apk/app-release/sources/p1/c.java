package p1;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f2386a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f2387b;
    public final Set c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2388d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2389e;

    /* renamed from: f  reason: collision with root package name */
    public final f f2390f;

    /* renamed from: g  reason: collision with root package name */
    public final Set f2391g;

    public c(String str, Set set, Set set2, int i5, int i6, f fVar, Set set3) {
        this.f2386a = str;
        this.f2387b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.f2388d = i5;
        this.f2389e = i6;
        this.f2390f = fVar;
        this.f2391g = Collections.unmodifiableSet(set3);
    }

    public static b a(u uVar) {
        return new b(uVar, new u[0]);
    }

    public static c b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(u.a(cls));
        for (Class cls2 : clsArr) {
            if (cls2 != null) {
                hashSet.add(u.a(cls2));
            } else {
                throw new NullPointerException("Null interface");
            }
        }
        return new c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new a(1, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f2387b.toArray()) + ">{" + this.f2388d + ", type=" + this.f2389e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
