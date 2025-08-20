package z1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteProgram;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
/* loaded from: classes.dex */
public final class b1 extends v0.g {

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ int f4427m = 0;

    /* renamed from: d  reason: collision with root package name */
    public final z0 f4428d;

    /* renamed from: e  reason: collision with root package name */
    public final l0.j f4429e;

    /* renamed from: f  reason: collision with root package name */
    public final g1 f4430f;

    /* renamed from: g  reason: collision with root package name */
    public final f.e f4431g;

    /* renamed from: h  reason: collision with root package name */
    public final androidx.lifecycle.l0 f4432h;

    /* renamed from: i  reason: collision with root package name */
    public final w0 f4433i;

    /* renamed from: j  reason: collision with root package name */
    public final y0 f4434j;

    /* renamed from: k  reason: collision with root package name */
    public SQLiteDatabase f4435k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4436l;

    public b1(Context context, String str, a2.f fVar, l0.j jVar, u1.z0 z0Var) {
        z0 z0Var2 = new z0(context, jVar, v(str, fVar));
        this.f4434j = new y0(this);
        this.f4428d = z0Var2;
        this.f4429e = jVar;
        this.f4430f = new g1(this, jVar);
        this.f4431g = new f.e(this, 18, jVar);
        this.f4432h = new androidx.lifecycle.l0(this, jVar);
        this.f4433i = new w0(this, z0Var);
    }

    public static void t(SQLiteProgram sQLiteProgram, Object[] objArr) {
        int i5;
        long longValue;
        for (int i6 = 0; i6 < objArr.length; i6++) {
            Object obj = objArr[i6];
            if (obj == null) {
                sQLiteProgram.bindNull(i6 + 1);
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i6 + 1, (String) obj);
            } else {
                if (obj instanceof Integer) {
                    i5 = i6 + 1;
                    longValue = ((Integer) obj).intValue();
                } else if (obj instanceof Long) {
                    i5 = i6 + 1;
                    longValue = ((Long) obj).longValue();
                } else if (obj instanceof Double) {
                    sQLiteProgram.bindDouble(i6 + 1, ((Double) obj).doubleValue());
                } else if (!(obj instanceof byte[])) {
                    z3.d.q("Unknown argument %s of type %s", obj, obj.getClass());
                    throw null;
                } else {
                    sQLiteProgram.bindBlob(i6 + 1, (byte[]) obj);
                }
                sQLiteProgram.bindLong(i5, longValue);
            }
        }
    }

    public static void u(Context context, a2.f fVar, String str) {
        String path = context.getDatabasePath(v(str, fVar)).getPath();
        String str2 = path + "-wal";
        File file = new File(path);
        File file2 = new File(path + "-journal");
        File file3 = new File(str2);
        try {
            h4.i.j(file);
            h4.i.j(file2);
            h4.i.j(file3);
        } catch (IOException e6) {
            throw new u1.j0("Failed to clear persistence." + e6, u1.i0.f3033f);
        }
    }

    public static String v(String str, a2.f fVar) {
        try {
            return "firestore." + URLEncoder.encode(str, "utf-8") + "." + URLEncoder.encode(fVar.c, "utf-8") + "." + URLEncoder.encode(fVar.f35d, "utf-8");
        } catch (UnsupportedEncodingException e6) {
            throw new AssertionError(e6);
        }
    }

    @Override // v0.g
    public final a d() {
        return this.f4431g;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.l0, z1.b, java.lang.Object] */
    @Override // v0.g
    public final b e(v1.f fVar) {
        ?? obj = new Object();
        obj.f280a = this;
        obj.f281b = this.f4429e;
        String str = fVar.f3141a;
        if (str == null) {
            str = "";
        }
        obj.c = str;
        return obj;
    }

    @Override // v0.g
    public final e f() {
        return new l0.j(11, this);
    }

    @Override // v0.g
    public final h g(v1.f fVar) {
        return new t0(this, this.f4429e, fVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [x1.r0, java.lang.Object, z1.g0] */
    @Override // v0.g
    public final g0 h(v1.f fVar, h hVar) {
        ?? obj = new Object();
        obj.f3518b = this;
        obj.c = this.f4429e;
        String str = fVar.f3141a;
        if (str == null) {
            str = "";
        }
        obj.f3520e = str;
        obj.f3521f = d2.n0.f960w;
        obj.f3519d = hVar;
        return obj;
    }

    @Override // v0.g
    public final h0 i() {
        return new o.k(9, this);
    }

    @Override // v0.g
    public final l0 j() {
        return this.f4433i;
    }

    @Override // v0.g
    public final m0 k() {
        return this.f4432h;
    }

    @Override // v0.g
    public final i1 l() {
        return this.f4430f;
    }

    @Override // v0.g
    public final boolean m() {
        return this.f4436l;
    }

    @Override // v0.g
    public final Object n(String str, e2.q qVar) {
        z3.d.p(1, "g", "Starting transaction: %s", str);
        this.f4435k.beginTransactionWithListener(this.f4434j);
        try {
            Object b6 = qVar.b();
            this.f4435k.setTransactionSuccessful();
            return b6;
        } finally {
            this.f4435k.endTransaction();
        }
    }

    @Override // v0.g
    public final void o(String str, Runnable runnable) {
        z3.d.p(1, "g", "Starting transaction: %s", str);
        this.f4435k.beginTransactionWithListener(this.f4434j);
        try {
            runnable.run();
            this.f4435k.setTransactionSuccessful();
        } finally {
            this.f4435k.endTransaction();
        }
    }

    @Override // v0.g
    public final void p() {
        z3.d.x("SQLitePersistence shutdown without start!", this.f4436l, new Object[0]);
        this.f4436l = false;
        this.f4435k.close();
        this.f4435k = null;
    }

    @Override // v0.g
    public final void q() {
        boolean z5 = true;
        z3.d.x("SQLitePersistence double-started!", !this.f4436l, new Object[0]);
        this.f4436l = true;
        try {
            this.f4435k = this.f4428d.getWritableDatabase();
            g1 g1Var = this.f4430f;
            if (g1Var.f4478a.x("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1").J(new b0(5, g1Var)) != 1) {
                z5 = false;
            }
            z3.d.x("Missing target_globals entry", z5, new Object[0]);
            this.f4433i.i(g1Var.f4480d);
        } catch (SQLiteDatabaseLockedException e6) {
            throw new RuntimeException("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e6);
        }
    }

    public final void w(String str, Object... objArr) {
        this.f4435k.execSQL(str, objArr);
    }

    public final androidx.lifecycle.l0 x(String str) {
        return new androidx.lifecycle.l0(this.f4435k, str);
    }
}
