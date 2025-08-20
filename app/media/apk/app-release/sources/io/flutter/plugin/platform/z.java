package io.flutter.plugin.platform;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.view.View;
/* loaded from: classes.dex */
public final class z {

    /* renamed from: i  reason: collision with root package name */
    public static final w f1709i = new VirtualDisplay.Callback();

    /* renamed from: a  reason: collision with root package name */
    public SingleViewPresentation f1710a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f1711b;
    public final a c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1712d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1713e;

    /* renamed from: f  reason: collision with root package name */
    public final h f1714f;

    /* renamed from: g  reason: collision with root package name */
    public final View.OnFocusChangeListener f1715g;

    /* renamed from: h  reason: collision with root package name */
    public VirtualDisplay f1716h;

    public z(Context context, a aVar, VirtualDisplay virtualDisplay, s3.i iVar, h hVar, m mVar, int i5) {
        this.f1711b = context;
        this.c = aVar;
        this.f1714f = hVar;
        this.f1715g = mVar;
        this.f1713e = i5;
        this.f1716h = virtualDisplay;
        this.f1712d = context.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(context, this.f1716h.getDisplay(), iVar, aVar, i5, mVar);
        this.f1710a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final void a() {
        this.f1710a.cancel();
        this.f1710a.detachState();
        this.f1716h.release();
        this.f1714f.release();
    }

    public final z0.n b() {
        SingleViewPresentation singleViewPresentation = this.f1710a;
        if (singleViewPresentation == null) {
            return null;
        }
        return ((s3.i) singleViewPresentation.getView()).f2731e;
    }

    public final void c(int i5, int i6, n nVar) {
        int i7;
        int i8 = 0;
        h hVar = this.f1714f;
        if (hVar != null) {
            i7 = hVar.getWidth();
        } else {
            i7 = 0;
        }
        if (i5 == i7) {
            if (hVar != null) {
                i8 = hVar.getHeight();
            }
            if (i6 == i8) {
                b().postDelayed(nVar, 0L);
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            z0.n b6 = b();
            hVar.h(i5, i6);
            this.f1716h.resize(i5, i6, this.f1712d);
            this.f1716h.setSurface(hVar.getSurface());
            b6.postDelayed(nVar, 0L);
            return;
        }
        boolean isFocused = b().isFocused();
        t detachState = this.f1710a.detachState();
        this.f1716h.setSurface(null);
        this.f1716h.release();
        hVar.h(i5, i6);
        this.f1716h = ((DisplayManager) this.f1711b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + this.f1713e, i5, i6, this.f1712d, hVar.getSurface(), 0, f1709i, null);
        z0.n b7 = b();
        b7.addOnAttachStateChangeListener(new x(b7, nVar));
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(this.f1711b, this.f1716h.getDisplay(), this.c, detachState, this.f1715g, isFocused);
        singleViewPresentation.show();
        this.f1710a.cancel();
        this.f1710a = singleViewPresentation;
    }
}
