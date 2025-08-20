package o;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
/* loaded from: classes.dex */
public final class f implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public v f2166a = null;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f2167b;

    public f(View view, b bVar) {
        this.f2167b = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        v a6 = v.a(windowInsets, view);
        if (Build.VERSION.SDK_INT < 30) {
            g.a(windowInsets, this.f2167b);
            if (a6.equals(this.f2166a)) {
                throw null;
            }
        }
        this.f2166a = a6;
        throw null;
    }
}
