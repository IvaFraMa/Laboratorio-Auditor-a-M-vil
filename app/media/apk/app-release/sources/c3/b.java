package c3;

import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import l0.j;
import o.a0;
/* loaded from: classes.dex */
public final class b implements j3.f {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f490a;

    /* renamed from: b  reason: collision with root package name */
    public final AssetManager f491b;
    public final g c;

    /* renamed from: d  reason: collision with root package name */
    public final j f492d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f493e;

    public b(FlutterJNI flutterJNI, AssetManager assetManager) {
        this.f493e = false;
        a0 a0Var = new a0(11, this);
        this.f490a = flutterJNI;
        this.f491b = assetManager;
        g gVar = new g(flutterJNI);
        this.c = gVar;
        gVar.b("flutter/isolate", a0Var);
        this.f492d = new j(gVar);
        if (flutterJNI.isAttached()) {
            this.f493e = true;
        }
    }

    public final void a(a aVar, List list) {
        if (this.f493e) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        u3.a.b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            this.f490a.runBundleAndSnapshotFromLibrary(aVar.f488a, aVar.c, aVar.f489b, this.f491b, list);
            this.f493e = true;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // j3.f
    public final void f(String str, j3.d dVar) {
        this.f492d.f(str, dVar);
    }

    @Override // j3.f
    public final void g(String str, ByteBuffer byteBuffer) {
        this.f492d.g(str, byteBuffer);
    }

    @Override // j3.f
    public final void l(String str, ByteBuffer byteBuffer, j3.e eVar) {
        this.f492d.l(str, byteBuffer, eVar);
    }
}
