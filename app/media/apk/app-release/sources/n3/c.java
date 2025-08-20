package n3;

import android.content.Context;
import java.util.HashMap;
/* loaded from: classes.dex */
public class c implements g3.a, j, h {
    public static final HashMap c = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public Context f2130a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2131b = false;

    /* JADX WARN: Type inference failed for: r4v0, types: [n3.l, java.lang.Object] */
    public static l c(l1.l lVar) {
        String str = lVar.f1935a;
        String str2 = lVar.f1938e;
        if (str2 == null) {
            str2 = null;
        }
        String str3 = lVar.f1940g;
        if (str3 == null) {
            str3 = null;
        }
        ?? obj = new Object();
        if (str != null) {
            obj.f2142a = str;
            String str4 = lVar.f1936b;
            if (str4 != null) {
                obj.f2143b = str4;
                if (str2 != null) {
                    obj.c = str2;
                    if (str3 != null) {
                        obj.f2144d = str3;
                        obj.f2145e = null;
                        obj.f2146f = lVar.c;
                        obj.f2147g = lVar.f1939f;
                        obj.f2148h = null;
                        obj.f2149i = lVar.f1937d;
                        obj.f2150j = null;
                        obj.f2151k = null;
                        obj.f2152l = null;
                        obj.f2153m = null;
                        obj.f2154n = null;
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

    public static void d(f1.i iVar, g gVar) {
        iVar.f1234a.b(new p1.a(11, gVar));
    }

    @Override // g3.a
    public final void a(l1.k kVar) {
        a2.l.w((j3.f) kVar.c, this);
        a2.l.v((j3.f) kVar.c, this);
        this.f2130a = (Context) kVar.f1929a;
    }

    @Override // g3.a
    public final void b(l1.k kVar) {
        this.f2130a = null;
        a2.l.w((j3.f) kVar.c, null);
        a2.l.v((j3.f) kVar.c, null);
    }
}
