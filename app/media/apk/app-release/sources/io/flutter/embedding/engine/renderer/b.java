package io.flutter.embedding.engine.renderer;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.r;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class b implements DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f1538a;

    public b(l lVar) {
        this.f1538a = lVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void d() {
        Iterator it = this.f1538a.f1575g.iterator();
        while (it.hasNext()) {
            FlutterRenderer$ImageReaderSurfaceProducer.access$200((FlutterRenderer$ImageReaderSurfaceProducer) it.next());
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void e(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void u(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void w(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void y(r rVar) {
    }
}
