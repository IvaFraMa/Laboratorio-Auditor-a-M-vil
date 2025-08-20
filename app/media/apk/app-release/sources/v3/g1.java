package v3;

import java.io.Serializable;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
/* loaded from: classes.dex */
public abstract class g1 {

    /* renamed from: d  reason: collision with root package name */
    public static final BitSet f3193d;

    /* renamed from: a  reason: collision with root package name */
    public final String f3194a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f3195b;
    public final Object c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            bitSet.set(c);
        }
        for (char c6 = 'a'; c6 <= 'z'; c6 = (char) (c6 + 1)) {
            bitSet.set(c6);
        }
        f3193d = bitSet;
    }

    public g1(String str, boolean z5, Object obj) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        m2.d0.j(lowerCase, "name");
        m2.d0.d("token must have at least 1 tchar", !lowerCase.isEmpty());
        if (lowerCase.equals("connection")) {
            j1.c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        for (int i5 = 0; i5 < lowerCase.length(); i5++) {
            char charAt = lowerCase.charAt(i5);
            if ((!z5 || charAt != ':' || i5 != 0) && !f3193d.get(charAt)) {
                throw new IllegalArgumentException(x4.x.t("Invalid character '%s' in key name '%s'", Character.valueOf(charAt), lowerCase));
            }
        }
        this.f3194a = lowerCase;
        this.f3195b = lowerCase.getBytes(g1.c.f1340a);
        this.c = obj;
    }

    public abstract Object a(byte[] bArr);

    public abstract byte[] b(Serializable serializable);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f3194a.equals(((g1) obj).f3194a);
    }

    public final int hashCode() {
        return this.f3194a.hashCode();
    }

    public final String toString() {
        return a2.l.o(new StringBuilder("Key{name='"), this.f3194a, "'}");
    }
}
