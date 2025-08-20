package a3;

import android.view.SurfaceHolder;
/* loaded from: classes.dex */
public final class m implements SurfaceHolder.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f118a;

    public m(n nVar) {
        this.f118a = nVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i5, int i6, int i7) {
        n nVar = this.f118a;
        io.flutter.embedding.engine.renderer.l lVar = nVar.c;
        if (lVar != null && !nVar.f120b) {
            if (lVar != null) {
                lVar.f1570a.onSurfaceChanged(i6, i7);
                return;
            }
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        n nVar = this.f118a;
        boolean z5 = true;
        nVar.f119a = true;
        if ((nVar.c == null || nVar.f120b) ? false : false) {
            nVar.e();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        n nVar = this.f118a;
        boolean z5 = false;
        nVar.f119a = false;
        io.flutter.embedding.engine.renderer.l lVar = nVar.c;
        if (lVar != null && !nVar.f120b) {
            z5 = true;
        }
        if (z5) {
            if (lVar != null) {
                lVar.g();
                return;
            }
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
    }
}
