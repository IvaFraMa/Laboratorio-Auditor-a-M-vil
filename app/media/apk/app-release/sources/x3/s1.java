package x3;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum EF0 uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class s1 {

    /* renamed from: e  reason: collision with root package name */
    public static final s1 f3998e;

    /* renamed from: f  reason: collision with root package name */
    public static final s1[] f3999f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ s1[] f4000g;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final v3.y1 f4001d;
    /* JADX INFO: Fake field, exist only in values array */
    s1 EF0;

    static {
        s1[] values;
        v3.y1 y1Var = v3.y1.f3324n;
        s1 s1Var = new s1("NO_ERROR", 0, 0, y1Var);
        v3.y1 y1Var2 = v3.y1.f3323m;
        s1 s1Var2 = new s1("PROTOCOL_ERROR", 1, 1, y1Var2);
        s1 s1Var3 = new s1("INTERNAL_ERROR", 2, 2, y1Var2);
        f3998e = s1Var3;
        f4000g = new s1[]{s1Var, s1Var2, s1Var3, new s1("FLOW_CONTROL_ERROR", 3, 3, y1Var2), new s1("SETTINGS_TIMEOUT", 4, 4, y1Var2), new s1("STREAM_CLOSED", 5, 5, y1Var2), new s1("FRAME_SIZE_ERROR", 6, 6, y1Var2), new s1("REFUSED_STREAM", 7, 7, y1Var), new s1("CANCEL", 8, 8, v3.y1.f3316f), new s1("COMPRESSION_ERROR", 9, 9, y1Var2), new s1("CONNECT_ERROR", 10, 10, y1Var2), new s1("ENHANCE_YOUR_CALM", 11, 11, v3.y1.f3321k.g("Bandwidth exhausted")), new s1("INADEQUATE_SECURITY", 12, 12, v3.y1.f3319i.g("Permission denied as protocol is not secure enough to call")), new s1("HTTP_1_1_REQUIRED", 13, 13, v3.y1.f3317g)};
        s1[] s1VarArr = new s1[values[values.length - 1].c + 1];
        for (s1 s1Var4 : values()) {
            s1VarArr[s1Var4.c] = s1Var4;
        }
        f3999f = s1VarArr;
    }

    public s1(String str, int i5, int i6, v3.y1 y1Var) {
        this.c = i6;
        String str2 = "HTTP/2 error code: " + name();
        if (y1Var.f3327b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" (");
            str2 = a2.l.o(sb, y1Var.f3327b, ")");
        }
        this.f4001d = y1Var.g(str2);
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) f4000g.clone();
    }
}
