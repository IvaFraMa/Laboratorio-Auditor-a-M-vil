package d0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import o.a0;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final ClassLoader f845a;

    /* renamed from: b  reason: collision with root package name */
    public final l0.j f846b;
    public final a0 c;

    public i(ClassLoader classLoader, l0.j jVar) {
        this.f845a = classLoader;
        this.f846b = jVar;
        this.c = new a0(classLoader);
    }

    public final WindowLayoutComponent a() {
        a0 a0Var = this.c;
        a0Var.getClass();
        try {
            h4.i.f(((ClassLoader) a0Var.f2161b).loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
            if (!v0.g.r("WindowExtensionsProvider#getWindowExtensions is not valid", new z.a(a0Var)) || !v0.g.r("WindowExtensions#getWindowLayoutComponent is not valid", new h(this, 3)) || !v0.g.r("FoldingFeature class is not valid", new h(this, 0))) {
                return null;
            }
            int a6 = a0.e.a();
            if (a6 == 1) {
                if (!b()) {
                    return null;
                }
            } else if (2 > a6 || a6 > Integer.MAX_VALUE || !b()) {
                return null;
            } else {
                if (!v0.g.r("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new h(this, 2))) {
                    return null;
                }
            }
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (ClassNotFoundException | NoClassDefFoundError | UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean b() {
        return v0.g.r("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new h(this, 1));
    }
}
