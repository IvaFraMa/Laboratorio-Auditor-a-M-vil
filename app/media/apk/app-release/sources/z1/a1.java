package z1;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
/* loaded from: classes.dex */
public final /* synthetic */ class a1 implements SQLiteDatabase.CursorFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object[] f4424a;

    public /* synthetic */ a1(Object[] objArr) {
        this.f4424a = objArr;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        b1.t(sQLiteQuery, this.f4424a);
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }
}
