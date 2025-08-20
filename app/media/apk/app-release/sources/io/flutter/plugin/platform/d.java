package io.flutter.plugin.platform;

import android.view.MotionEvent;
/* loaded from: classes.dex */
public final class d extends a3.l {

    /* renamed from: g  reason: collision with root package name */
    public a f1647g;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        io.flutter.view.j jVar;
        a aVar = this.f1647g;
        if (aVar != null && (jVar = aVar.f1638a) != null && jVar.e(motionEvent, true)) {
            return true;
        }
        return super.onHoverEvent(motionEvent);
    }
}
