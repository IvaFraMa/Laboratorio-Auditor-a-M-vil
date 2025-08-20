package io.flutter.embedding.engine.renderer;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ io.flutter.view.o f1541d;

    public /* synthetic */ d(io.flutter.view.o oVar, int i5) {
        this.c = i5;
        this.f1541d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        io.flutter.view.o oVar = this.f1541d;
        switch (i5) {
            case 0:
                FlutterRenderer$ImageReaderSurfaceProducer.a((FlutterRenderer$ImageReaderSurfaceProducer) oVar);
                return;
            default:
                ((i) oVar).getClass();
                return;
        }
    }
}
