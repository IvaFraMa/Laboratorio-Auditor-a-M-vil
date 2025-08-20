package z1;

import android.database.sqlite.SQLiteTransactionListener;
/* loaded from: classes.dex */
public final class y0 implements SQLiteTransactionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b1 f4587a;

    public y0(b1 b1Var) {
        this.f4587a = b1Var;
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onBegin() {
        this.f4587a.f4433i.u();
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onCommit() {
        this.f4587a.f4433i.r();
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onRollback() {
    }
}
