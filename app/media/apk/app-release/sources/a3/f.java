package a3;

import android.os.Build;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class f implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f92a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f93b;

    public /* synthetic */ f(int i5, Object obj) {
        this.f92a = i5;
        this.f93b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        int i5 = this.f92a;
        Object obj = this.f93b;
        switch (i5) {
            case 0:
                i iVar = (i) obj;
                iVar.f96a.getClass();
                iVar.f101g = false;
                return;
            case 1:
                return;
            default:
                w wVar = (w) obj;
                wVar.f136g = false;
                Iterator it = wVar.f135f.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.m) it.next()).a();
                }
                return;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        int i5 = this.f92a;
        Object obj = this.f93b;
        switch (i5) {
            case 0:
                i iVar = (i) obj;
                e eVar = (e) iVar.f96a;
                if (Build.VERSION.SDK_INT >= 29) {
                    eVar.reportFullyDrawn();
                } else {
                    eVar.getClass();
                }
                iVar.f101g = true;
                iVar.f102h = true;
                return;
            case 1:
                n nVar = (n) obj;
                nVar.setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.l lVar = nVar.c;
                if (lVar != null) {
                    lVar.f1570a.removeIsDisplayingFlutterUiListener(this);
                    return;
                }
                return;
            default:
                w wVar = (w) obj;
                wVar.f136g = true;
                Iterator it = wVar.f135f.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.m) it.next()).b();
                }
                return;
        }
    }
}
