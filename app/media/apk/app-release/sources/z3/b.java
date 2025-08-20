package z3;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final b f4610e;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4611a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f4612b;
    public final String[] c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4613d;

    static {
        a[] aVarArr = {a.TLS_AES_128_GCM_SHA256, a.TLS_AES_256_GCM_SHA384, a.TLS_CHACHA20_POLY1305_SHA256, a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, a.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, a.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, a.TLS_RSA_WITH_AES_128_GCM_SHA256, a.TLS_RSA_WITH_AES_256_GCM_SHA384, a.TLS_RSA_WITH_AES_128_CBC_SHA, a.TLS_RSA_WITH_AES_256_CBC_SHA, a.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        m.a aVar = new m.a(true);
        aVar.a(aVarArr);
        m mVar = m.f4646d;
        m mVar2 = m.f4647e;
        aVar.b(mVar, mVar2);
        if (aVar.f1948a) {
            aVar.f1949b = true;
            b bVar = new b(aVar);
            f4610e = bVar;
            m.a aVar2 = new m.a(bVar);
            aVar2.b(mVar, mVar2, m.f4648f, m.f4649g);
            if (aVar2.f1948a) {
                aVar2.f1949b = true;
                new b(aVar2);
                new b(new m.a(false));
                return;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public b(m.a aVar) {
        this.f4611a = aVar.f1948a;
        this.f4612b = aVar.c;
        this.c = aVar.f1950d;
        this.f4613d = aVar.f1949b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            boolean z5 = bVar.f4611a;
            boolean z6 = this.f4611a;
            if (z6 != z5) {
                return false;
            }
            return !z6 || (Arrays.equals(this.f4612b, bVar.f4612b) && Arrays.equals(this.c, bVar.c) && this.f4613d == bVar.f4613d);
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4611a) {
            return ((((527 + Arrays.hashCode(this.f4612b)) * 31) + Arrays.hashCode(this.c)) * 31) + (!this.f4613d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List unmodifiableList;
        String obj;
        m mVar;
        if (this.f4611a) {
            String[] strArr = this.f4612b;
            if (strArr == null) {
                unmodifiableList = null;
            } else {
                a[] aVarArr = new a[strArr.length];
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    String str = strArr[i5];
                    if (str.startsWith("SSL_")) {
                        str = "TLS_" + str.substring(4);
                    }
                    aVarArr[i5] = a.valueOf(str);
                }
                String[] strArr2 = n.f4652a;
                unmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) aVarArr.clone()));
            }
            if (unmodifiableList == null) {
                obj = "[use default]";
            } else {
                obj = unmodifiableList.toString();
            }
            StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
            sb.append(obj);
            sb.append(", tlsVersions=");
            String[] strArr3 = this.c;
            m[] mVarArr = new m[strArr3.length];
            for (int i6 = 0; i6 < strArr3.length; i6++) {
                String str2 = strArr3[i6];
                if ("TLSv1.3".equals(str2)) {
                    mVar = m.f4646d;
                } else if ("TLSv1.2".equals(str2)) {
                    mVar = m.f4647e;
                } else if ("TLSv1.1".equals(str2)) {
                    mVar = m.f4648f;
                } else if ("TLSv1".equals(str2)) {
                    mVar = m.f4649g;
                } else if ("SSLv3".equals(str2)) {
                    mVar = m.f4650h;
                } else {
                    throw new IllegalArgumentException(a2.l.m("Unexpected TLS version: ", str2));
                }
                mVarArr[i6] = mVar;
            }
            String[] strArr4 = n.f4652a;
            sb.append(Collections.unmodifiableList(Arrays.asList((Object[]) mVarArr.clone())));
            sb.append(", supportsTlsExtensions=");
            sb.append(this.f4613d);
            sb.append(")");
            return sb.toString();
        }
        return "ConnectionSpec()";
    }
}
