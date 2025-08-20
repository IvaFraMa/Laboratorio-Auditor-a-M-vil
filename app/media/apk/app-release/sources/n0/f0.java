package n0;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class f0 extends Fragment implements g {

    /* renamed from: a  reason: collision with root package name */
    public final Map f2070a = Collections.synchronizedMap(new g.l());

    /* renamed from: b  reason: collision with root package name */
    public int f2071b = 0;
    public Bundle c;

    static {
        new WeakHashMap();
    }

    @Override // n0.g
    public final Activity d() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f2070a.values()) {
            lifecycleCallback.getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        for (LifecycleCallback lifecycleCallback : this.f2070a.values()) {
            lifecycleCallback.b(i5, i6, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2071b = 1;
        this.c = bundle;
        for (Map.Entry entry : this.f2070a.entrySet()) {
            ((LifecycleCallback) entry.getValue()).c(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f2071b = 5;
        for (LifecycleCallback lifecycleCallback : this.f2070a.values()) {
            lifecycleCallback.getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f2071b = 3;
        for (LifecycleCallback lifecycleCallback : this.f2070a.values()) {
            lifecycleCallback.d();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f2070a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).e(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f2071b = 2;
        for (LifecycleCallback lifecycleCallback : this.f2070a.values()) {
            lifecycleCallback.f();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f2071b = 4;
        for (LifecycleCallback lifecycleCallback : this.f2070a.values()) {
            lifecycleCallback.g();
        }
    }
}
