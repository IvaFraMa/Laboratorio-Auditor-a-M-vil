package io.flutter.view;

import a3.w;
import android.view.accessibility.AccessibilityManager;
/* loaded from: classes.dex */
public final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f1722a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f1723b;

    public c(j jVar, AccessibilityManager accessibilityManager) {
        this.f1723b = jVar;
        this.f1722a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z5) {
        j jVar = this.f1723b;
        if (jVar.f1796u) {
            return;
        }
        boolean z6 = false;
        if (!z5) {
            jVar.i(false);
            g gVar = jVar.f1791o;
            if (gVar != null) {
                jVar.g(gVar.f1752b, 256);
                jVar.f1791o = null;
            }
        }
        l0.j jVar2 = jVar.f1794s;
        if (jVar2 != null) {
            boolean isEnabled = this.f1722a.isEnabled();
            w wVar = (w) jVar2.f1897b;
            int i5 = w.f130y;
            if (!wVar.f137h.f425b.f1570a.getIsSoftwareRenderingEnabled() && !isEnabled && !z5) {
                z6 = true;
            }
            wVar.setWillNotDraw(z6);
        }
    }
}
