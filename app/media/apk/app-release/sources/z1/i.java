package z1;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f4483a;

    /* renamed from: b  reason: collision with root package name */
    public final r1.d f4484b;

    public i(int i5, r1.d dVar) {
        this.f4483a = i5;
        this.f4484b = dVar;
    }

    public static i a(int i5, HashMap hashMap) {
        r1.d dVar = a2.h.f37a;
        for (Map.Entry entry : hashMap.entrySet()) {
            dVar = dVar.l((a2.i) entry.getKey(), ((i0) entry.getValue()).f4485a);
        }
        return new i(i5, dVar);
    }
}
