package a3;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;
/* loaded from: classes.dex */
public final class u extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f126a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f127b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(Object obj, Handler handler, int i5) {
        super(handler);
        this.f126a = i5;
        this.f127b = obj;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.f126a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        switch (this.f126a) {
            case 0:
                super.onChange(z5);
                w wVar = (w) this.f127b;
                if (wVar.f137h == null) {
                    return;
                }
                wVar.d();
                return;
            default:
                onChange(z5, null);
                return;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5, Uri uri) {
        switch (this.f126a) {
            case 1:
                io.flutter.view.j jVar = (io.flutter.view.j) this.f127b;
                if (jVar.f1796u) {
                    return;
                }
                if (Settings.Global.getFloat(jVar.f1782f, "transition_animation_scale", 1.0f) == 0.0f) {
                    jVar.f1788l |= 4;
                } else {
                    jVar.f1788l &= -5;
                }
                ((FlutterJNI) jVar.f1779b.f2502b).setAccessibilityFeatures(jVar.f1788l);
                return;
            default:
                super.onChange(z5, uri);
                return;
        }
    }
}
