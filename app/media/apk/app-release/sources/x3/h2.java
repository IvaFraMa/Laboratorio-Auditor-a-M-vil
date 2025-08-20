package x3;

import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class h2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3769a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3770b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public int f3771d;

    public h2() {
        this.f3769a = 2;
        this.f3770b = new h2[256];
        this.c = 0;
        this.f3771d = 0;
    }

    public final SocketAddress a() {
        switch (this.f3769a) {
            case 0:
                return (SocketAddress) ((v3.c0) ((List) this.f3770b).get(this.c)).f3158a.get(this.f3771d);
            default:
                if (c()) {
                    return (SocketAddress) ((v3.c0) ((List) this.f3770b).get(this.c)).f3158a.get(this.f3771d);
                }
                throw new IllegalStateException("Index is past the end of the address group list");
        }
    }

    public final boolean b() {
        if (!c()) {
            return false;
        }
        int i5 = this.f3771d + 1;
        this.f3771d = i5;
        if (i5 < ((v3.c0) ((List) this.f3770b).get(this.c)).f3158a.size()) {
            return true;
        }
        int i6 = this.c + 1;
        this.c = i6;
        this.f3771d = 0;
        if (i6 >= ((List) this.f3770b).size()) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        switch (this.f3769a) {
            case 0:
                if (this.c >= ((List) this.f3770b).size()) {
                    return false;
                }
                return true;
            default:
                if (this.c >= ((List) this.f3770b).size()) {
                    return false;
                }
                return true;
        }
    }

    public final void d() {
        switch (this.f3769a) {
            case 0:
                this.c = 0;
                this.f3771d = 0;
                return;
            default:
                this.c = 0;
                this.f3771d = 0;
                return;
        }
    }

    public final boolean e(SocketAddress socketAddress) {
        switch (this.f3769a) {
            case 0:
                for (int i5 = 0; i5 < ((List) this.f3770b).size(); i5++) {
                    int indexOf = ((v3.c0) ((List) this.f3770b).get(i5)).f3158a.indexOf(socketAddress);
                    if (indexOf != -1) {
                        this.c = i5;
                        this.f3771d = indexOf;
                        return true;
                    }
                }
                return false;
            default:
                for (int i6 = 0; i6 < ((List) this.f3770b).size(); i6++) {
                    int indexOf2 = ((v3.c0) ((List) this.f3770b).get(i6)).f3158a.indexOf(socketAddress);
                    if (indexOf2 != -1) {
                        this.c = i6;
                        this.f3771d = indexOf2;
                        return true;
                    }
                }
                return false;
        }
    }

    public h2(int i5, int i6) {
        this.f3769a = 2;
        this.f3770b = null;
        this.c = i5;
        int i7 = i6 & 7;
        this.f3771d = i7 == 0 ? 8 : i7;
    }

    public h2(int i5, List list) {
        this.f3769a = i5;
        if (i5 != 1) {
            this.f3770b = list;
        } else {
            this.f3770b = list == null ? Collections.emptyList() : list;
        }
    }
}
