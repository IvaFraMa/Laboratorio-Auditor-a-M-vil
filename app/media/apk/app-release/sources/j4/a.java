package j4;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {
    public static final a c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ a[] f1851d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j4.a] */
    static {
        ?? r02 = new Enum("COROUTINE_SUSPENDED", 0);
        c = r02;
        f1851d = new a[]{r02, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f1851d.clone();
    }
}
