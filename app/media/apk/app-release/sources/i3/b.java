package i3;

import android.util.Log;
import android.window.BackEvent;
import j3.s;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import q.w;
/* loaded from: classes.dex */
public final class b implements j3.d {

    /* renamed from: a  reason: collision with root package name */
    public final w f1467a;

    /* renamed from: b  reason: collision with root package name */
    public final j3.n f1468b;

    public b(c3.b bVar, int i5) {
        if (i5 != 1) {
            o.k kVar = new o.k(14, this);
            this.f1468b = kVar;
            w wVar = new w(bVar, "flutter/backgesture", s.f1847b, null);
            this.f1467a = wVar;
            wVar.j(kVar);
            return;
        }
        l0.j jVar = new l0.j(19, this);
        this.f1468b = jVar;
        w wVar2 = new w(bVar, "flutter/navigation", j3.k.f1842b, null);
        this.f1467a = wVar2;
        wVar2.j(jVar);
    }

    public static HashMap a(BackEvent backEvent) {
        float touchX;
        float touchY;
        float progress;
        int swipeEdge;
        HashMap hashMap = new HashMap(3);
        touchX = backEvent.getTouchX();
        touchY = backEvent.getTouchY();
        hashMap.put("touchOffset", (Float.isNaN(touchX) || Float.isNaN(touchY)) ? null : Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY)));
        progress = backEvent.getProgress();
        hashMap.put("progress", Float.valueOf(progress));
        swipeEdge = backEvent.getSwipeEdge();
        hashMap.put("swipeEdge", Integer.valueOf(swipeEdge));
        return hashMap;
    }

    @Override // j3.d
    public final void i(ByteBuffer byteBuffer, c3.f fVar) {
        w wVar = this.f1467a;
        try {
            this.f1468b.n(((j3.p) wVar.c).e(byteBuffer), new j(this, 1, fVar));
        } catch (RuntimeException e6) {
            Log.e("MethodChannel#" + ((String) wVar.f2502b), "Failed to handle method call", e6);
            fVar.a(((j3.p) wVar.c).g(e6.getMessage(), Log.getStackTraceString(e6)));
        }
    }

    public b(w wVar, j3.n nVar) {
        this.f1467a = wVar;
        this.f1468b = nVar;
    }
}
