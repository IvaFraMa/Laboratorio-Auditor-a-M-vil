package z1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements e2.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4526a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f4527b;

    public /* synthetic */ p0(int i5, ArrayList arrayList) {
        this.f4526a = i5;
        this.f4527b = arrayList;
    }

    @Override // e2.i
    public final void accept(Object obj) {
        int i5 = this.f4526a;
        List list = this.f4527b;
        switch (i5) {
            case 0:
                list.add(new a2.i(a2.p.l(((Cursor) obj).getString(0))));
                return;
            case 1:
                list.add(((Cursor) obj).getString(0));
                return;
            default:
                list.add(h4.i.i(((Cursor) obj).getString(0)));
                return;
        }
    }
}
