package q;

import android.content.DialogInterface;
import android.util.Log;
/* loaded from: classes.dex */
public class l extends r implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: l  reason: collision with root package name */
    public final k f2474l = new k(this);

    /* renamed from: m  reason: collision with root package name */
    public int f2475m = -1;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2476n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2477o;

    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (!this.f2476n) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            if (!this.f2477o) {
                this.f2477o = true;
                this.f2476n = true;
                if (this.f2475m >= 0) {
                    v h5 = h();
                    int i5 = this.f2475m;
                    if (i5 >= 0) {
                        synchronized (h5.f2499a) {
                        }
                        this.f2475m = -1;
                        return;
                    }
                    throw new IllegalArgumentException(c0.c("Bad id: ", i5));
                }
                a aVar = new a(h());
                aVar.a(new x(3, this));
                aVar.b(true);
            }
        }
    }
}
