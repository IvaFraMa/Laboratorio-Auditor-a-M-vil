package v3;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import x3.a4;
import x3.u4;
/* loaded from: classes.dex */
public final class m implements o {
    @Override // v3.o
    public final String a() {
        return "gzip";
    }

    @Override // v3.o
    public final InputStream b(u4 u4Var) {
        return new GZIPInputStream(u4Var);
    }

    @Override // v3.o
    public final OutputStream c(a4 a4Var) {
        return new GZIPOutputStream(a4Var);
    }
}
