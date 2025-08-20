package g0;

import androidx.window.sidecar.SidecarDisplayFeature;
/* loaded from: classes.dex */
public final class f extends q4.h implements p4.l {

    /* renamed from: d  reason: collision with root package name */
    public static final f f1320d = new q4.h(1);

    @Override // p4.l
    /* renamed from: b */
    public final Boolean h(SidecarDisplayFeature sidecarDisplayFeature) {
        h4.i.g(sidecarDisplayFeature, "$this$require");
        boolean z5 = true;
        if (sidecarDisplayFeature.getType() == 1 && sidecarDisplayFeature.getRect().width() != 0 && sidecarDisplayFeature.getRect().height() != 0) {
            z5 = false;
        }
        return Boolean.valueOf(z5);
    }
}
