package o3;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public m f2357a;

    /* renamed from: b  reason: collision with root package name */
    public w f2358b;
    public Long c;

    /* renamed from: d  reason: collision with root package name */
    public Long f2359d;

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList(4);
        m mVar = this.f2357a;
        arrayList.add(mVar == null ? null : Integer.valueOf(mVar.c));
        w wVar = this.f2358b;
        arrayList.add(wVar != null ? wVar.b() : null);
        arrayList.add(this.c);
        arrayList.add(this.f2359d);
        return arrayList;
    }
}
