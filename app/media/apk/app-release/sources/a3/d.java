package a3;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
/* loaded from: classes.dex */
public final class d implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f82a;

    public d(e eVar) {
        this.f82a = eVar;
    }

    public final void onBackCancelled() {
        e eVar = this.f82a;
        if (eVar.l("cancelBackGesture")) {
            i iVar = eVar.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                cVar.f432j.f1467a.d("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        e eVar = this.f82a;
        if (eVar.l("commitBackGesture")) {
            i iVar = eVar.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                cVar.f432j.f1467a.d("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        e eVar = this.f82a;
        if (eVar.l("updateBackGestureProgress")) {
            i iVar = eVar.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                i3.b bVar = cVar.f432j;
                bVar.getClass();
                bVar.f1467a.d("updateBackGestureProgress", i3.b.a(backEvent), null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        e eVar = this.f82a;
        if (eVar.l("startBackGesture")) {
            i iVar = eVar.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                i3.b bVar = cVar.f432j;
                bVar.getClass();
                bVar.f1467a.d("startBackGesture", i3.b.a(backEvent), null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
        }
    }
}
