package j2;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    public static volatile c f1830b;

    /* renamed from: a  reason: collision with root package name */
    public HashSet f1831a;

    public final Set a() {
        Set unmodifiableSet;
        synchronized (this.f1831a) {
            unmodifiableSet = Collections.unmodifiableSet(this.f1831a);
        }
        return unmodifiableSet;
    }
}
