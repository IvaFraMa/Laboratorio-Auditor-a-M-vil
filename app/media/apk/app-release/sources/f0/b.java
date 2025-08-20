package f0;

import androidx.window.extensions.layout.WindowLayoutInfo;
import h4.i;
import p4.l;
import q4.g;
/* loaded from: classes.dex */
public final /* synthetic */ class b extends g implements l {
    public b(f fVar) {
        super(1, fVar, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V");
    }

    @Override // p4.l
    public final Object h(Object obj) {
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
        i.g(windowLayoutInfo, "p0");
        ((f) this.f2585d).accept(windowLayoutInfo);
        return g4.i.f1357a;
    }
}
