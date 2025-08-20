package u1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q0 {
    public static final q0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final q0 f3084d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ q0[] f3085e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u1.q0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u1.q0] */
    static {
        ?? r02 = new Enum("DEFAULT", 0);
        c = r02;
        ?? r12 = new Enum("CACHE", 1);
        f3084d = r12;
        f3085e = new q0[]{r02, r12};
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f3085e.clone();
    }
}
