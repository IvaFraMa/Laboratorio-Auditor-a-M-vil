package i3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d  reason: collision with root package name */
    public static final e f1474d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ e[] f1475e;
    public String c;
    /* JADX INFO: Fake field, exist only in values array */
    e EF0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [i3.e, java.lang.Enum] */
    static {
        ?? r02 = new Enum("PLAIN_TEXT", 0);
        r02.c = "text/plain";
        f1474d = r02;
        f1475e = new e[]{r02};
    }

    public static e a(String str) {
        e[] values;
        for (e eVar : values()) {
            if (eVar.c.equals(str)) {
                return eVar;
            }
        }
        throw new NoSuchFieldException("No such ClipboardContentFormat: ".concat(str));
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f1475e.clone();
    }
}
