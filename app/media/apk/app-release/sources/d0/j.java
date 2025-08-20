package d0;

import androidx.window.extensions.layout.WindowLayoutComponent;
/* loaded from: classes.dex */
public final class j extends q4.h implements p4.a {

    /* renamed from: d  reason: collision with root package name */
    public static final j f847d = new q4.h(0);

    @Override // p4.a
    public final Object a() {
        i iVar;
        WindowLayoutComponent a6;
        Object obj;
        try {
            ClassLoader classLoader = l.class.getClassLoader();
            if (classLoader != null) {
                iVar = new i(classLoader, new l0.j(classLoader));
            } else {
                iVar = null;
            }
            if (iVar == null || (a6 = iVar.a()) == null) {
                return null;
            }
            h4.i.f(classLoader, "loader");
            l0.j jVar = new l0.j(classLoader);
            int a7 = a0.e.a();
            if (a7 >= 2) {
                obj = new f0.d(a6);
            } else if (a7 == 1) {
                obj = new f0.c(a6, jVar);
            } else {
                obj = new Object();
            }
            return obj;
        } catch (Throwable unused) {
            k kVar = k.f848a;
            return null;
        }
    }
}
