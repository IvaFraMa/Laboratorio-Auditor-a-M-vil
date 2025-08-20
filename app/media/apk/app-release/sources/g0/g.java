package g0;

import androidx.window.sidecar.SidecarDisplayFeature;
/* loaded from: classes.dex */
public final class g extends q4.h implements p4.l {

    /* renamed from: d  reason: collision with root package name */
    public static final g f1321d = new q4.h(1);

    @Override // p4.l
    /* renamed from: b */
    public final Boolean h(SidecarDisplayFeature sidecarDisplayFeature) {
        h4.i.g(sidecarDisplayFeature, "$this$require");
        return Boolean.valueOf(sidecarDisplayFeature.getRect().left == 0 || sidecarDisplayFeature.getRect().top == 0);
    }
}
