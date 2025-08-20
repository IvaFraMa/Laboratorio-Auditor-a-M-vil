package q;

import android.content.res.Configuration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2499a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final w f2500b = new w(0);
    public final AtomicInteger c;

    public v() {
        new ArrayList();
        new l1.b(this);
        this.c = new AtomicInteger();
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        new ArrayList();
        new f.e(this);
        new CopyOnWriteArrayList();
        new ArrayDeque();
    }

    public final void a(Configuration configuration, boolean z5) {
        for (r rVar : this.f2500b.c()) {
            if (rVar != null) {
                rVar.onConfigurationChanged(configuration);
                if (z5) {
                    rVar.f2488d.a(configuration, true);
                }
            }
        }
    }

    public final void b(boolean z5) {
        for (r rVar : this.f2500b.c()) {
            if (rVar != null) {
                rVar.onLowMemory();
                if (z5) {
                    rVar.f2488d.b(true);
                }
            }
        }
    }

    public final void c() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    /* renamed from: d */
    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        sb.append("null");
        sb.append("}}");
        return sb.toString();
    }
}
