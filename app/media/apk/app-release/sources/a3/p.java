package a3;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.FlutterJNI;
/* loaded from: classes.dex */
public final class p extends TextureView implements io.flutter.embedding.engine.renderer.n {

    /* renamed from: a  reason: collision with root package name */
    public boolean f123a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f124b;
    public io.flutter.embedding.engine.renderer.l c;

    /* renamed from: d  reason: collision with root package name */
    public Surface f125d;

    public p(e eVar) {
        super(eVar, null);
        this.f123a = false;
        this.f124b = false;
        setSurfaceTextureListener(new o(this));
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void a(io.flutter.embedding.engine.renderer.l lVar) {
        io.flutter.embedding.engine.renderer.l lVar2 = this.c;
        if (lVar2 != null) {
            lVar2.g();
        }
        this.c = lVar;
        d();
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void b() {
        if (this.c == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f124b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void c() {
        if (this.c != null) {
            if (getWindowToken() != null) {
                io.flutter.embedding.engine.renderer.l lVar = this.c;
                if (lVar != null) {
                    lVar.g();
                    Surface surface = this.f125d;
                    if (surface != null) {
                        surface.release();
                        this.f125d = null;
                    }
                } else {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
            }
            this.c = null;
            return;
        }
        Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void d() {
        if (this.c == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f123a) {
            e();
        }
        this.f124b = false;
    }

    public final void e() {
        if (this.c != null && getSurfaceTexture() != null) {
            Surface surface = this.f125d;
            if (surface != null) {
                surface.release();
                this.f125d = null;
            }
            Surface surface2 = new Surface(getSurfaceTexture());
            this.f125d = surface2;
            io.flutter.embedding.engine.renderer.l lVar = this.c;
            boolean z5 = this.f124b;
            if (!z5) {
                lVar.g();
            }
            lVar.c = surface2;
            FlutterJNI flutterJNI = lVar.f1570a;
            if (z5) {
                flutterJNI.onSurfaceWindowChanged(surface2);
                return;
            } else {
                flutterJNI.onSurfaceCreated(surface2);
                return;
            }
        }
        throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.c;
    }

    public void setRenderSurface(Surface surface) {
        this.f125d = surface;
    }
}
