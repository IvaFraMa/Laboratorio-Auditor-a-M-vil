package i3;

import j3.s;
import java.util.HashMap;
import q.w;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1505a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f1506b;
    public final w c;

    /* renamed from: d  reason: collision with root package name */
    public j3.o f1507d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1508e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1509f;

    public k(c3.b bVar, boolean z5) {
        w wVar = new w(bVar, "flutter/restoration", s.f1847b, null);
        this.f1508e = false;
        this.f1509f = false;
        o.k kVar = new o.k(17, this);
        this.c = wVar;
        this.f1505a = z5;
        wVar.j(kVar);
    }

    public static HashMap a(byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put("enabled", Boolean.TRUE);
        hashMap.put("data", bArr);
        return hashMap;
    }
}
