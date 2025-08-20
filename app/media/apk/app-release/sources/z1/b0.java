package z1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final /* synthetic */ class b0 implements e2.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4425a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4426b;

    public /* synthetic */ b0(int i5, Object obj) {
        this.f4425a = i5;
        this.f4426b = obj;
    }

    @Override // e2.i
    public final void accept(Object obj) {
        int i5 = this.f4425a;
        Object obj2 = this.f4426b;
        switch (i5) {
            case 0:
                long[] jArr = (long[]) obj2;
                Long l5 = (Long) obj;
                jArr[0] = jArr[0] + 1;
                return;
            case 1:
                ((ArrayList) obj2).add(h4.i.i(((Cursor) obj).getString(0)));
                return;
            case 2:
                Cursor cursor = (Cursor) obj;
                ((Map) obj2).put(Integer.valueOf(cursor.getInt(0)), new a2.c(cursor.getLong(1), new a2.b(new a2.q(new l1.p(cursor.getLong(2), cursor.getInt(3))), new a2.i(h4.i.i(cursor.getString(4))), cursor.getInt(5))));
                return;
            case 3:
                Boolean[] boolArr = (Boolean[]) obj2;
                try {
                    if ("BUILD_OVERLAYS".equals(((Cursor) obj).getString(0))) {
                        boolArr[0] = Boolean.TRUE;
                        return;
                    }
                    return;
                } catch (IllegalArgumentException e6) {
                    z3.d.q("SQLitePersistence.DataMigration failed to parse: %s", e6);
                    throw null;
                }
            case 4:
                ((Set) obj2).add(((Cursor) obj).getString(0));
                return;
            case 5:
                g1 g1Var = (g1) obj2;
                Cursor cursor2 = (Cursor) obj;
                g1Var.getClass();
                g1Var.c = cursor2.getInt(0);
                g1Var.f4480d = cursor2.getInt(1);
                g1Var.f4481e = new a2.q(new l1.p(cursor2.getLong(2), cursor2.getInt(3)));
                g1Var.f4482f = cursor2.getLong(4);
                return;
            default:
                o.a0 a0Var = (o.a0) obj2;
                a0Var.f2161b = ((r1.g) a0Var.f2161b).f(new a2.i(h4.i.i(((Cursor) obj).getString(0))));
                return;
        }
    }
}
