package u1;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public final class t {

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f3088b = Pattern.compile("[~*/\\[\\]]");
    public static final t c = new t(a2.m.f43d);

    /* renamed from: a  reason: collision with root package name */
    public final a2.m f3089a;

    public t(a2.m mVar) {
        this.f3089a = mVar;
    }

    public static t a(String str) {
        if (str != null) {
            z3.d.i("Use FieldPath.of() for field names containing '~*/[]'.", !f3088b.matcher(str).find(), new Object[0]);
            try {
                return b(str.split("\\.", -1));
            } catch (IllegalArgumentException unused) {
                throw new IllegalArgumentException(a2.l.n("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
            }
        }
        throw new NullPointerException("Provided field path must not be null.");
    }

    public static t b(String... strArr) {
        z3.d.i("Invalid field path. Provided path must not be empty.", strArr.length > 0, new Object[0]);
        int i5 = 0;
        while (i5 < strArr.length) {
            String str = strArr[i5];
            boolean z5 = (str == null || str.isEmpty()) ? false : true;
            StringBuilder sb = new StringBuilder("Invalid field name at argument ");
            i5++;
            sb.append(i5);
            sb.append(". Field names must not be null or empty.");
            z3.d.i(sb.toString(), z5, new Object[0]);
        }
        return new t(Arrays.asList(strArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        return this.f3089a.equals(((t) obj).f3089a);
    }

    public final int hashCode() {
        return this.f3089a.hashCode();
    }

    public final String toString() {
        return this.f3089a.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(List list) {
        this.f3089a = list.isEmpty() ? a2.m.f44e : new a2.e(list);
    }
}
