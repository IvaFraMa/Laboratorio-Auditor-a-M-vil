package v3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t1 {
    public static final t1 c;

    /* renamed from: d  reason: collision with root package name */
    public static final t1 f3277d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ t1[] f3278e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, v3.t1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, v3.t1] */
    static {
        ?? r02 = new Enum("NONE", 0);
        c = r02;
        Enum r12 = new Enum("INTEGRITY", 1);
        ?? r32 = new Enum("PRIVACY_AND_INTEGRITY", 2);
        f3277d = r32;
        f3278e = new t1[]{r02, r12, r32};
    }

    public static t1 valueOf(String str) {
        return (t1) Enum.valueOf(t1.class, str);
    }

    public static t1[] values() {
        return (t1[]) f3278e.clone();
    }
}
