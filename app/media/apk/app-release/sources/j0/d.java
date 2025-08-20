package j0;

import android.content.Context;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f1823a;

    /* renamed from: b  reason: collision with root package name */
    public final a.a f1824b;
    public final a.a c;

    public d() {
        a.a aVar = new a.a(27);
        a.a aVar2 = new a.a(26);
        this.f1823a = new HashSet();
        this.f1824b = aVar;
        this.c = aVar2;
    }

    public static void c(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public final File a(Context context, String str, String str2) {
        boolean z5;
        this.f1824b.getClass();
        String i5 = a.a.i(str);
        if (str2 != null && str2.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            return new File(context.getDir("lib", 0), i5);
        }
        File dir = context.getDir("lib", 0);
        return new File(dir, i5 + "." + str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x012a, code lost:
        if (((java.util.zip.ZipFile) r2) != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012c, code lost:
        ((java.util.zip.ZipFile) r2).close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016d, code lost:
        if (((java.util.zip.ZipFile) r2) != null) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.content.Context r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.d.b(android.content.Context, java.lang.String, java.lang.String):void");
    }
}
