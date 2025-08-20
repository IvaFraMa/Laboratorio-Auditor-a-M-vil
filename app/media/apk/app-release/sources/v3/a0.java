package v3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public final class a0 {
    public static final g1.d c = new g1.d(String.valueOf(','), 0);

    /* renamed from: d  reason: collision with root package name */
    public static final a0 f3147d = new a0(n.f3229a, false, new a0(new Object(), true, new a0()));

    /* renamed from: a  reason: collision with root package name */
    public final Map f3148a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f3149b;

    public a0() {
        this.f3148a = new LinkedHashMap(0);
        this.f3149b = new byte[0];
    }

    public a0(o oVar, boolean z5, a0 a0Var) {
        String a6 = oVar.a();
        m2.d0.d("Comma is currently not allowed in message encoding", !a6.contains(","));
        int size = a0Var.f3148a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(a0Var.f3148a.containsKey(oVar.a()) ? size : size + 1);
        for (z zVar : a0Var.f3148a.values()) {
            String a7 = zVar.f3328a.a();
            if (!a7.equals(a6)) {
                linkedHashMap.put(a7, new z(zVar.f3328a, zVar.f3329b));
            }
        }
        linkedHashMap.put(a6, new z(oVar, z5));
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f3148a = unmodifiableMap;
        HashSet hashSet = new HashSet(unmodifiableMap.size());
        for (Map.Entry entry : unmodifiableMap.entrySet()) {
            if (((z) entry.getValue()).f3329b) {
                hashSet.add((String) entry.getKey());
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        g1.d dVar = c;
        dVar.getClass();
        Iterator it = unmodifiableSet.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                CharSequence obj = next instanceof CharSequence ? (CharSequence) next : next.toString();
                while (true) {
                    sb.append(obj);
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append((CharSequence) dVar.f1343b);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    obj = next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString();
                }
            }
            this.f3149b = sb.toString().getBytes(Charset.forName("US-ASCII"));
        } catch (IOException e6) {
            throw new AssertionError(e6);
        }
    }
}
