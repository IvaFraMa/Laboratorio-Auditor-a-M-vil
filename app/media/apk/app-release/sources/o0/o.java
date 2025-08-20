package o0;

import android.app.Activity;
import android.content.Intent;
/* loaded from: classes.dex */
public final class o extends q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Intent f2271a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f2272b;
    public final /* synthetic */ int c = 2;

    public o(Activity activity, Intent intent) {
        this.f2271a = intent;
        this.f2272b = activity;
    }

    @Override // o0.q
    public final void a() {
        Intent intent = this.f2271a;
        if (intent != null) {
            this.f2272b.startActivityForResult(intent, this.c);
        }
    }
}
