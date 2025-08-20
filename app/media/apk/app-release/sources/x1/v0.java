package x1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v0 {
    public static final v0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final v0 f3546d;

    /* renamed from: e  reason: collision with root package name */
    public static final v0 f3547e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ v0[] f3548f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x1.v0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, x1.v0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, x1.v0] */
    static {
        ?? r02 = new Enum("NONE", 0);
        c = r02;
        ?? r12 = new Enum("LOCAL", 1);
        f3546d = r12;
        ?? r32 = new Enum("SYNCED", 2);
        f3547e = r32;
        f3548f = new v0[]{r02, r12, r32};
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) f3548f.clone();
    }
}
