package g1;

import androidx.lifecycle.l0;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final String f1344a;

    /* renamed from: b  reason: collision with root package name */
    public final l0 f1345b;
    public l0 c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1346d;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.l0, java.lang.Object] */
    public f(String str) {
        ?? obj = new Object();
        this.f1345b = obj;
        this.c = obj;
        this.f1346d = false;
        this.f1344a = str;
    }

    public final void a(long j5, String str) {
        d(String.valueOf(j5), str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.l0, java.lang.Object] */
    public final void b(Object obj, String str) {
        ?? obj2 = new Object();
        this.c.c = obj2;
        this.c = obj2;
        obj2.f281b = obj;
        obj2.f280a = str;
    }

    public final void c(String str, boolean z5) {
        d(String.valueOf(z5), str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.l0, java.lang.Object] */
    public final void d(String str, String str2) {
        ?? obj = new Object();
        this.c.c = obj;
        this.c = obj;
        obj.f281b = str;
        obj.f280a = str2;
    }

    public final String toString() {
        boolean z5 = this.f1346d;
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f1344a);
        sb.append('{');
        String str = "";
        for (l0 l0Var = (l0) this.f1345b.c; l0Var != null; l0Var = (l0) l0Var.c) {
            Object obj = l0Var.f281b;
            if ((l0Var instanceof e) || obj != null || !z5) {
                sb.append(str);
                Object obj2 = l0Var.f280a;
                if (((String) obj2) != null) {
                    sb.append((String) obj2);
                    sb.append('=');
                }
                if (obj == null || !obj.getClass().isArray()) {
                    sb.append(obj);
                } else {
                    String deepToString = Arrays.deepToString(new Object[]{obj});
                    sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                }
                str = ", ";
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
