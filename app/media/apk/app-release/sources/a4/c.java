package a4;

import v3.x0;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final e5.h f167d;

    /* renamed from: e  reason: collision with root package name */
    public static final e5.h f168e;

    /* renamed from: f  reason: collision with root package name */
    public static final e5.h f169f;

    /* renamed from: g  reason: collision with root package name */
    public static final e5.h f170g;

    /* renamed from: h  reason: collision with root package name */
    public static final e5.h f171h;

    /* renamed from: a  reason: collision with root package name */
    public final e5.h f172a;

    /* renamed from: b  reason: collision with root package name */
    public final e5.h f173b;
    public final int c;

    static {
        e5.h hVar = e5.h.f1198f;
        f167d = x0.f(":status");
        f168e = x0.f(":method");
        f169f = x0.f(":path");
        f170g = x0.f(":scheme");
        f171h = x0.f(":authority");
        x0.f(":host");
        x0.f(":version");
    }

    public c(e5.h hVar, e5.h hVar2) {
        this.f172a = hVar;
        this.f173b = hVar2;
        this.c = hVar2.b() + hVar.b() + 32;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f172a.equals(cVar.f172a) && this.f173b.equals(cVar.f173b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f173b.hashCode() + ((this.f172a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return String.format("%s: %s", this.f172a.k(), this.f173b.k());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(e5.h hVar, String str) {
        this(hVar, x0.f(str));
        e5.h hVar2 = e5.h.f1198f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String str, String str2) {
        this(x0.f(str), x0.f(str2));
        e5.h hVar = e5.h.f1198f;
    }
}
