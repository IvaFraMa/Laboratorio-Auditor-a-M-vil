package z1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
/* loaded from: classes.dex */
public final class z0 extends SQLiteOpenHelper {
    public final l0.j c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4590d;

    public z0(Context context, l0.j jVar, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 17);
        this.c = jVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f4590d = true;
        sQLiteDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", new String[0]).close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.f4590d) {
            onConfigure(sQLiteDatabase);
        }
        new f.e(sQLiteDatabase, 19, this.c).F(0);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
        if (!this.f4590d) {
            onConfigure(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.f4590d) {
            onConfigure(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
        if (!this.f4590d) {
            onConfigure(sQLiteDatabase);
        }
        new f.e(sQLiteDatabase, 19, this.c).F(i5);
    }
}
