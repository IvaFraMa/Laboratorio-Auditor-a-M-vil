package d2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k {
    public static final k c;

    /* renamed from: d  reason: collision with root package name */
    public static final k f934d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ k[] f935e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d2.k] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d2.k] */
    static {
        ?? r02 = new Enum("UNREACHABLE", 0);
        c = r02;
        ?? r12 = new Enum("REACHABLE", 1);
        f934d = r12;
        f935e = new k[]{r02, r12};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f935e.clone();
    }
}
