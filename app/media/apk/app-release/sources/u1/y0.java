package u1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y0 {
    public static final y0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final y0 f3101d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ y0[] f3102e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u1.y0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u1.y0] */
    static {
        ?? r02 = new Enum("EXCLUDE", 0);
        c = r02;
        ?? r12 = new Enum("INCLUDE", 1);
        f3101d = r12;
        f3102e = new y0[]{r02, r12};
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) f3102e.clone();
    }
}
