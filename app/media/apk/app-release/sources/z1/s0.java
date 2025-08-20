package z1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final /* synthetic */ class s0 implements e2.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4552a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4553b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s0(Object obj, int i5, Object obj2) {
        this.f4552a = i5;
        this.f4553b = obj;
        this.c = obj2;
    }

    @Override // e2.i
    public final void accept(Object obj) {
        a2.c cVar;
        boolean z5;
        int i5 = this.f4552a;
        boolean z6 = true;
        Object obj2 = this.c;
        Object obj3 = this.f4553b;
        switch (i5) {
            case 0:
                t0 t0Var = (t0) obj3;
                Map map = (Map) obj2;
                Cursor cursor = (Cursor) obj;
                t0Var.getClass();
                try {
                    int i6 = cursor.getInt(0);
                    String string = cursor.getString(1);
                    l0.j jVar = t0Var.f4556b;
                    k2.g z7 = k2.g.z(cursor.getBlob(2));
                    jVar.getClass();
                    ArrayList t5 = l0.j.t(z7);
                    if (map.containsKey(Integer.valueOf(i6))) {
                        cVar = (a2.c) map.get(Integer.valueOf(i6));
                    } else {
                        cVar = a2.a.f23e;
                    }
                    t0Var.u(new a2.a(i6, string, t5, cVar));
                    return;
                } catch (com.google.protobuf.q0 e6) {
                    z3.d.q("Failed to decode index: " + e6, new Object[0]);
                    throw null;
                }
            case 1:
                x1.r0 r0Var = (x1.r0) obj3;
                Cursor cursor2 = (Cursor) obj;
                r0Var.getClass();
                ((List) obj2).add(r0Var.m(cursor2.getInt(0), cursor2.getBlob(1)));
                return;
            case 2:
                SQLiteStatement sQLiteStatement = (SQLiteStatement) obj2;
                a2.p pVar = (a2.p) obj;
                if (((o.a0) obj3).g(pVar)) {
                    String f6 = pVar.f();
                    sQLiteStatement.clearBindings();
                    sQLiteStatement.bindString(1, f6);
                    sQLiteStatement.bindString(2, h4.i.k((a2.p) pVar.k()));
                    sQLiteStatement.execute();
                    return;
                }
                return;
            case 3:
                SQLiteStatement sQLiteStatement2 = (SQLiteStatement) obj2;
                ((boolean[]) obj3)[0] = true;
                String string2 = ((Cursor) obj).getString(0);
                a2.p i7 = h4.i.i(string2);
                sQLiteStatement2.clearBindings();
                sQLiteStatement2.bindLong(1, i7.c.size());
                sQLiteStatement2.bindString(2, string2);
                if (sQLiteStatement2.executeUpdateDelete() == -1) {
                    z6 = false;
                }
                z3.d.x("Failed to update document path", z6, new Object[0]);
                return;
            case 4:
                f.e eVar = (f.e) obj3;
                String str = (String) obj2;
                eVar.getClass();
                int i8 = ((Cursor) obj).getInt(0);
                SQLiteStatement compileStatement = ((SQLiteDatabase) eVar.f1222b).compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
                compileStatement.bindString(1, str);
                compileStatement.bindLong(2, i8);
                if (compileStatement.executeUpdateDelete() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Mutation batch (%s, %d) did not exist", z5, str, Integer.valueOf(i8));
                ((SQLiteDatabase) eVar.f1222b).execSQL("DELETE FROM document_mutations WHERE uid = ? AND batch_id = ?", new Object[]{str, Integer.valueOf(i8)});
                return;
            case 5:
                g1 g1Var = (g1) obj3;
                e2.i iVar = (e2.i) obj2;
                g1Var.getClass();
                try {
                    iVar.accept(g1Var.f4479b.w(c2.g.M(((Cursor) obj).getBlob(0))));
                    return;
                } catch (com.google.protobuf.q0 e7) {
                    z3.d.q("TargetData failed to parse: %s", e7);
                    throw null;
                }
            default:
                d2.b0 b0Var = (d2.b0) obj3;
                b0Var.getClass();
                ((e2.g) obj2).a(new q.b(b0Var, 24, (d2.k) obj));
                return;
        }
    }
}
