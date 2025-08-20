package n3;

import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f1.i f2132d;

    public /* synthetic */ d(int i5, f1.i iVar) {
        this.c = i5;
        this.f2132d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        f1.i iVar = this.f2132d;
        switch (i5) {
            case 0:
                FlutterFirebasePluginRegistry.b(iVar);
                return;
            default:
                HashMap hashMap = o3.g.f2326h;
                try {
                    iVar.b(null);
                    return;
                } catch (Exception e6) {
                    iVar.a(e6);
                    return;
                }
        }
    }
}
