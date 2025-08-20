package v3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m1 {
    public static final m1 c;

    /* renamed from: d  reason: collision with root package name */
    public static final m1 f3226d;

    /* renamed from: e  reason: collision with root package name */
    public static final m1 f3227e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ m1[] f3228f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [v3.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [v3.m1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [v3.m1, java.lang.Enum] */
    static {
        ?? r02 = new Enum("UNARY", 0);
        c = r02;
        Enum r12 = new Enum("CLIENT_STREAMING", 1);
        ?? r32 = new Enum("SERVER_STREAMING", 2);
        f3226d = r32;
        ?? r5 = new Enum("BIDI_STREAMING", 3);
        f3227e = r5;
        f3228f = new m1[]{r02, r12, r32, r5, new Enum("UNKNOWN", 4)};
    }

    public static m1 valueOf(String str) {
        return (m1) Enum.valueOf(m1.class, str);
    }

    public static m1[] values() {
        return (m1[]) f3228f.clone();
    }
}
