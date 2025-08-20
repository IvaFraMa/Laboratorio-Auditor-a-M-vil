package u1;

import android.database.Cursor;
/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements e2.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3015a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3016b;

    public /* synthetic */ f0(String str, int i5) {
        this.f3015a = i5;
        this.f3016b = str;
    }

    @Override // e2.o
    public final Object apply(Object obj) {
        switch (this.f3015a) {
            case 0:
                x1.a0 a0Var = (x1.a0) obj;
                a0Var.d();
                f1.i iVar = new f1.i();
                a0Var.f3388d.a(new q.c(a0Var, this.f3016b, iVar, 5));
                return iVar.f1234a;
            default:
                String str = this.f3016b;
                Cursor cursor = (Cursor) obj;
                if (cursor == null) {
                    return null;
                }
                return new w1.e(str, cursor.getInt(0), new a2.q(new l1.p(cursor.getLong(1), cursor.getInt(2))), cursor.getInt(3), cursor.getLong(4));
        }
    }
}
