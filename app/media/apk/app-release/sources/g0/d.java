package g0;

import androidx.window.sidecar.SidecarDisplayFeature;
/* loaded from: classes.dex */
public final class d extends q4.h implements p4.l {

    /* renamed from: d  reason: collision with root package name */
    public static final d f1318d = new q4.h(1);

    @Override // p4.l
    /* renamed from: b */
    public final Boolean h(SidecarDisplayFeature sidecarDisplayFeature) {
        h4.i.g(sidecarDisplayFeature, "$this$require");
        boolean z5 = true;
        if (sidecarDisplayFeature.getType() != 1 && sidecarDisplayFeature.getType() != 2) {
            z5 = false;
        }
        return Boolean.valueOf(z5);
    }
}
