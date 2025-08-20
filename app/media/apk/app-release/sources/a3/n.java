package a3;

import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;
/* loaded from: classes.dex */
public final class n extends SurfaceView implements io.flutter.embedding.engine.renderer.n {

    /* renamed from: a  reason: collision with root package name */
    public boolean f119a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f120b;
    public io.flutter.embedding.engine.renderer.l c;

    /* renamed from: d  reason: collision with root package name */
    public final f f121d;

    public n(e eVar, boolean z5) {
        super(eVar, null);
        this.f119a = false;
        this.f120b = false;
        m mVar = new m(this);
        this.f121d = new f(1, this);
        if (z5) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(mVar);
        setAlpha(0.0f);
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void a(io.flutter.embedding.engine.renderer.l lVar) {
        io.flutter.embedding.engine.renderer.l lVar2 = this.c;
        if (lVar2 != null) {
            lVar2.g();
            this.c.f1570a.removeIsDisplayingFlutterUiListener(this.f121d);
        }
        this.c = lVar;
        d();
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void b() {
        if (this.c == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f120b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void c() {
        if (this.c != null) {
            if (getWindowToken() != null) {
                io.flutter.embedding.engine.renderer.l lVar = this.c;
                if (lVar != null) {
                    lVar.g();
                } else {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
            }
            setAlpha(0.0f);
            this.c.f1570a.removeIsDisplayingFlutterUiListener(this.f121d);
            this.c = null;
            return;
        }
        Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void d() {
        io.flutter.embedding.engine.renderer.l lVar = this.c;
        if (lVar == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        FlutterJNI flutterJNI = lVar.f1570a;
        f fVar = this.f121d;
        flutterJNI.addIsDisplayingFlutterUiListener(fVar);
        if (lVar.f1572d) {
            fVar.b();
        }
        if (this.f119a) {
            e();
        }
        this.f120b = false;
    }

    public final void e() {
        if (this.c != null && getHolder() != null) {
            io.flutter.embedding.engine.renderer.l lVar = this.c;
            Surface surface = getHolder().getSurface();
            boolean z5 = this.f120b;
            if (!z5) {
                lVar.g();
            }
            lVar.c = surface;
            FlutterJNI flutterJNI = lVar.f1570a;
            if (z5) {
                flutterJNI.onSurfaceWindowChanged(surface);
                return;
            } else {
                flutterJNI.onSurfaceCreated(surface);
                return;
            }
        }
        throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i5 = iArr[0];
        region.op(i5, iArr[1], (getRight() + i5) - getLeft(), (getBottom() + iArr[1]) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.c;
    }
}
