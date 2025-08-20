package u0;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f2995a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f2996b;

    public d(Context context, Intent intent) {
        this.f2995a = context;
        this.f2996b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f2995a.startActivity(this.f2996b);
        } catch (ActivityNotFoundException e6) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e6);
        }
    }
}
