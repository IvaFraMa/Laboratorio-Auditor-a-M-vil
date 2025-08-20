package q;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class s implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2495a = 2;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2496b;
    public final Object c;

    public s(g0.l lVar, Activity activity) {
        this.f2496b = lVar;
        this.c = new WeakReference(activity);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        IBinder iBinder;
        Window window;
        WindowManager.LayoutParams attributes;
        int i5 = this.f2495a;
        Object obj = this.c;
        switch (i5) {
            case 1:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                int i6 = o.i.f2168a;
                o.e.c(view2);
                return;
            default:
                h4.i.g(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) obj).get();
                if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                } else {
                    iBinder = null;
                }
                if (activity != null && iBinder != null) {
                    ((g0.l) this.f2496b).g(iBinder, activity);
                    return;
                }
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f2495a) {
            case 1:
                return;
            default:
                h4.i.g(view, "view");
                return;
        }
    }
}
