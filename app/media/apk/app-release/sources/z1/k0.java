package z1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k0 {
    public static final k0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final k0 f4501d;

    /* renamed from: e  reason: collision with root package name */
    public static final k0 f4502e;

    /* renamed from: f  reason: collision with root package name */
    public static final k0 f4503f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ k0[] f4504g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [z1.k0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [z1.k0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [z1.k0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [z1.k0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("LISTEN", 0);
        c = r02;
        ?? r12 = new Enum("EXISTENCE_FILTER_MISMATCH", 1);
        f4501d = r12;
        ?? r32 = new Enum("EXISTENCE_FILTER_MISMATCH_BLOOM", 2);
        f4502e = r32;
        ?? r5 = new Enum("LIMBO_RESOLUTION", 3);
        f4503f = r5;
        f4504g = new k0[]{r02, r12, r32, r5};
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f4504g.clone();
    }
}
