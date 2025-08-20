package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public final class q extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final a f1692a;

    /* renamed from: b  reason: collision with root package name */
    public final View f1693b;

    public q(Context context, a aVar, z0.n nVar) {
        super(context);
        this.f1692a = aVar;
        this.f1693b = nVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.j jVar = this.f1692a.f1638a;
        if (jVar == null) {
            return false;
        }
        return jVar.a(this.f1693b, view, accessibilityEvent);
    }
}
