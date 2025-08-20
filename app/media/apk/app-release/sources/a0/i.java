package a0;

import a2.l;
/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: b  reason: collision with root package name */
    public final Object f15b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final int f16d;

    /* renamed from: e  reason: collision with root package name */
    public final g f17e;

    public i(Object obj, int i5, g gVar) {
        h4.i.g(obj, "value");
        l.r(i5, "verificationMode");
        this.f15b = obj;
        this.c = "h";
        this.f16d = i5;
        this.f17e = gVar;
    }

    @Override // a0.h
    public final Object a() {
        return this.f15b;
    }

    @Override // a0.h
    public final h c(String str, p4.l lVar) {
        return ((Boolean) lVar.h(this.f15b)).booleanValue() ? this : new f(this.f15b, this.c, str, this.f17e, this.f16d);
    }
}
