package b4;

import d2.b;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f466a;

    /* renamed from: b  reason: collision with root package name */
    public final int f467b;
    public final String c;

    public a(b bVar) {
        Object obj = bVar.c;
        this.f466a = (String) bVar.f868d;
        int i5 = bVar.f867b;
        if (i5 == -1) {
            String str = (String) obj;
            if (str.equals("http")) {
                i5 = 80;
            } else if (str.equals("https")) {
                i5 = 443;
            } else {
                i5 = -1;
            }
        }
        this.f467b = i5;
        this.c = bVar.toString();
    }

    public static int a(char c) {
        if (c < '0' || c > '9') {
            if (c < 'a' || c > 'f') {
                if (c < 'A' || c > 'F') {
                    return -1;
                }
                return c - '7';
            }
            return c - 'W';
        }
        return c - '0';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return this.c;
    }
}
