package o0;

import android.content.Intent;
/* loaded from: classes.dex */
public final class p extends q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Intent f2273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0.g f2274b;

    public p(Intent intent, n0.g gVar) {
        this.f2273a = intent;
        this.f2274b = gVar;
    }

    @Override // o0.q
    public final void a() {
        Intent intent = this.f2273a;
        if (intent != null) {
            this.f2274b.startActivityForResult(intent, 2);
        }
    }
}
