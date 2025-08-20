package v3;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: d  reason: collision with root package name */
    public static final b f3157d = new b("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* renamed from: a  reason: collision with root package name */
    public final List f3158a;

    /* renamed from: b  reason: collision with root package name */
    public final c f3159b;
    public final int c;

    public c0(SocketAddress socketAddress) {
        this(Collections.singletonList(socketAddress), c.f3155b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            List list = this.f3158a;
            if (list.size() != c0Var.f3158a.size()) {
                return false;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                if (!((SocketAddress) list.get(i5)).equals(c0Var.f3158a.get(i5))) {
                    return false;
                }
            }
            return this.f3159b.equals(c0Var.f3159b);
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return "[" + this.f3158a + "/" + this.f3159b + "]";
    }

    public c0(List list, c cVar) {
        m2.d0.d("addrs is empty", !list.isEmpty());
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f3158a = unmodifiableList;
        m2.d0.j(cVar, "attrs");
        this.f3159b = cVar;
        this.c = unmodifiableList.hashCode();
    }
}
