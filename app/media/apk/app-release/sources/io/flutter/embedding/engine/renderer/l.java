package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.lifecycle.b0;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class l implements r {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f1570a;
    public Surface c;

    /* renamed from: h  reason: collision with root package name */
    public final a f1576h;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicLong f1571b = new AtomicLong(0);

    /* renamed from: d  reason: collision with root package name */
    public boolean f1572d = false;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f1573e = new Handler();

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f1574f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f1575g = new ArrayList();

    public l(FlutterJNI flutterJNI) {
        a aVar = new a(this);
        this.f1576h = aVar;
        this.f1570a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(aVar);
        b0.f253i.f258f.a(new b(this));
    }

    public final void a(io.flutter.view.o oVar) {
        HashSet hashSet = this.f1574f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((io.flutter.view.o) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(oVar));
    }

    public final TextureRegistry$ImageTextureEntry b() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f1571b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f1570a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer c() {
        if (Build.VERSION.SDK_INT >= 29) {
            long andIncrement = this.f1571b.getAndIncrement();
            FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
            this.f1570a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer);
            a(flutterRenderer$ImageReaderSurfaceProducer);
            this.f1575g.add(flutterRenderer$ImageReaderSurfaceProducer);
            return flutterRenderer$ImageReaderSurfaceProducer;
        }
        i d6 = d();
        return new o(d6.f1549a, this.f1573e, this.f1570a, d6);
    }

    public final i d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f1571b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        i iVar = new i(this, andIncrement, surfaceTexture);
        this.f1570a.registerTexture(iVar.f1549a, iVar.f1550b);
        a(iVar);
        return iVar;
    }

    public final void e(int i5) {
        Iterator it = this.f1574f.iterator();
        while (it.hasNext()) {
            io.flutter.view.o oVar = (io.flutter.view.o) ((WeakReference) it.next()).get();
            if (oVar != null) {
                oVar.onTrimMemory(i5);
            } else {
                it.remove();
            }
        }
    }

    public final void f(io.flutter.view.o oVar) {
        HashSet hashSet = this.f1574f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == oVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void g() {
        if (this.c != null) {
            this.f1570a.onSurfaceDestroyed();
            if (this.f1572d) {
                this.f1576h.a();
            }
            this.f1572d = false;
            this.c = null;
        }
    }
}
