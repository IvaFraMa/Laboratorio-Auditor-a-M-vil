package a5;

import z4.p;
/* loaded from: classes.dex */
public final class a extends k4.c {

    /* renamed from: f  reason: collision with root package name */
    public p f206f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ Object f207g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ b f208h;

    /* renamed from: i  reason: collision with root package name */
    public int f209i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, i4.e eVar) {
        super(eVar);
        this.f208h = bVar;
    }

    @Override // k4.a
    public final Object i(Object obj) {
        this.f207g = obj;
        this.f209i |= Integer.MIN_VALUE;
        return this.f208h.b(null, this);
    }
}
