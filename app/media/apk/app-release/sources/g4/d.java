package g4;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class d implements Serializable {
    public final Throwable c;

    public d(Throwable th) {
        h4.i.g(th, "exception");
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (h4.i.b(this.c, ((d) obj).c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.c + ')';
    }
}
