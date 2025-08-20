package z1;

import android.database.Cursor;
/* loaded from: classes.dex */
public final /* synthetic */ class v0 implements e2.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4573a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e2.i f4574b;

    public /* synthetic */ v0(e2.i iVar, int i5) {
        this.f4573a = i5;
        this.f4574b = iVar;
    }

    @Override // e2.i
    public final void accept(Object obj) {
        int i5 = this.f4573a;
        e2.i iVar = this.f4574b;
        switch (i5) {
            case 0:
                iVar.accept(Long.valueOf(((Cursor) obj).getLong(0)));
                return;
            case 1:
                iVar.accept((a2.p) h4.i.i(((Cursor) obj).getString(0)).k());
                return;
            default:
                iVar.accept((a2.p) h4.i.i(((Cursor) obj).getString(0)).k());
                return;
        }
    }
}
