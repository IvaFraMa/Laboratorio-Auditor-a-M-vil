package a3;
/* loaded from: classes.dex */
public final class v implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.l f128a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f129b;
    public final /* synthetic */ w c;

    public v(w wVar, io.flutter.embedding.engine.renderer.l lVar, b.a aVar) {
        this.c = wVar;
        this.f128a = lVar;
        this.f129b = aVar;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        l lVar;
        this.f128a.f1570a.removeIsDisplayingFlutterUiListener(this);
        this.f129b.run();
        w wVar = this.c;
        if (!(wVar.f133d instanceof l) && (lVar = wVar.c) != null) {
            lVar.c();
            l lVar2 = wVar.c;
            if (lVar2 != null) {
                lVar2.f111a.close();
                wVar.removeView(wVar.c);
                wVar.c = null;
            }
        }
    }
}
