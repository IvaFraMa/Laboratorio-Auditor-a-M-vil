package s3;

import android.content.Context;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashMap;
/* loaded from: classes.dex */
public class m implements g3.a, h3.a {

    /* renamed from: a  reason: collision with root package name */
    public androidx.lifecycle.m f2788a;

    @Override // g3.a
    public final void a(l1.k kVar) {
        j jVar = new j((j3.f) kVar.c, (Context) kVar.f1929a, new o.a0(18, this));
        HashMap hashMap = ((b3.i) kVar.f1932e).f464a;
        if (!hashMap.containsKey("plugins.flutter.dev/google_maps_android")) {
            hashMap.put("plugins.flutter.dev/google_maps_android", jVar);
        }
    }

    @Override // g3.a
    public final void b(l1.k kVar) {
    }

    @Override // h3.a
    public final void c() {
        this.f2788a = null;
    }

    @Override // h3.a
    public final void d(b3.d dVar) {
        this.f2788a = ((HiddenLifecycleReference) dVar.f443b).getLifecycle();
    }

    @Override // h3.a
    public final void e() {
        this.f2788a = null;
    }

    @Override // h3.a
    public final void f(b3.d dVar) {
        d(dVar);
    }
}
