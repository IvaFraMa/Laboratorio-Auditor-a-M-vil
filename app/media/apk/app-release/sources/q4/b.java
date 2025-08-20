package q4;

import java.io.Serializable;
/* loaded from: classes.dex */
public abstract class b implements u4.a, Serializable {
    public transient u4.a c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2585d;

    /* renamed from: e  reason: collision with root package name */
    public final Class f2586e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2587f;

    /* renamed from: g  reason: collision with root package name */
    public final String f2588g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2589h;

    public b(Object obj, Class cls, String str, String str2, boolean z5) {
        this.f2585d = obj;
        this.f2586e = cls;
        this.f2587f = str;
        this.f2588g = str2;
        this.f2589h = z5;
    }

    public abstract u4.a b();

    public final c c() {
        Class cls = this.f2586e;
        if (cls == null) {
            return null;
        }
        if (this.f2589h) {
            n.f2598a.getClass();
            return new i(cls);
        }
        return n.a(cls);
    }
}
