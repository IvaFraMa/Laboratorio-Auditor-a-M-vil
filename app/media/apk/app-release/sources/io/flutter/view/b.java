package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;
import q.w;
/* loaded from: classes.dex */
public final class b implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f1721a;

    public b(j jVar) {
        this.f1721a = jVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z5) {
        j jVar = this.f1721a;
        if (jVar.f1796u) {
            return;
        }
        boolean z6 = false;
        w wVar = jVar.f1779b;
        if (z5) {
            o.k kVar = jVar.f1797v;
            wVar.c = kVar;
            ((FlutterJNI) wVar.f2502b).setAccessibilityDelegate(kVar);
            ((FlutterJNI) wVar.f2502b).setSemanticsEnabled(true);
        } else {
            jVar.i(false);
            wVar.c = null;
            ((FlutterJNI) wVar.f2502b).setAccessibilityDelegate(null);
            ((FlutterJNI) wVar.f2502b).setSemanticsEnabled(false);
        }
        l0.j jVar2 = jVar.f1794s;
        if (jVar2 != null) {
            boolean isTouchExplorationEnabled = jVar.c.isTouchExplorationEnabled();
            a3.w wVar2 = (a3.w) jVar2.f1897b;
            int i5 = a3.w.f130y;
            if (!wVar2.f137h.f425b.f1570a.getIsSoftwareRenderingEnabled() && !z5 && !isTouchExplorationEnabled) {
                z6 = true;
            }
            wVar2.setWillNotDraw(z6);
        }
    }
}
