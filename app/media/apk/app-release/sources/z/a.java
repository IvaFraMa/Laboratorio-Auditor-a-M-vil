package z;

import h4.i;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import o.a0;
import q4.h;
/* loaded from: classes.dex */
public final class a extends h implements p4.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a0 f4390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(a0 a0Var) {
        super(0);
        this.f4390d = a0Var;
    }

    @Override // p4.a
    public final Object a() {
        a0 a0Var = this.f4390d;
        Class<?> loadClass = ((ClassLoader) a0Var.f2161b).loadClass("androidx.window.extensions.WindowExtensionsProvider");
        i.f(loadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
        boolean z5 = false;
        Method declaredMethod = loadClass.getDeclaredMethod("getWindowExtensions", new Class[0]);
        Class<?> loadClass2 = ((ClassLoader) a0Var.f2161b).loadClass("androidx.window.extensions.WindowExtensions");
        i.f(loadClass2, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
        i.f(declaredMethod, "getWindowExtensionsMethod");
        if (declaredMethod.getReturnType().equals(loadClass2) && Modifier.isPublic(declaredMethod.getModifiers())) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }
}
