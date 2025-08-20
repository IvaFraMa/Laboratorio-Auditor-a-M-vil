package a3;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
/* loaded from: classes.dex */
public final class o implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f122a;

    public o(p pVar) {
        this.f122a = pVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i5, int i6) {
        p pVar = this.f122a;
        boolean z5 = true;
        pVar.f123a = true;
        if ((pVar.c == null || pVar.f124b) ? false : false) {
            pVar.e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        p pVar = this.f122a;
        boolean z5 = false;
        pVar.f123a = false;
        io.flutter.embedding.engine.renderer.l lVar = pVar.c;
        if (lVar != null && !pVar.f124b) {
            z5 = true;
        }
        if (z5) {
            if (lVar != null) {
                lVar.g();
                Surface surface = pVar.f125d;
                if (surface != null) {
                    surface.release();
                    pVar.f125d = null;
                }
            } else {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
        }
        Surface surface2 = pVar.f125d;
        if (surface2 != null) {
            surface2.release();
            pVar.f125d = null;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i5, int i6) {
        p pVar = this.f122a;
        io.flutter.embedding.engine.renderer.l lVar = pVar.c;
        if (lVar != null && !pVar.f124b) {
            if (lVar != null) {
                lVar.f1570a.onSurfaceChanged(i5, i6);
                return;
            }
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
