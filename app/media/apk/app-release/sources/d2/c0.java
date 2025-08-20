package d2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c0 {
    public static final c0 c;

    /* renamed from: d  reason: collision with root package name */
    public static final c0 f897d;

    /* renamed from: e  reason: collision with root package name */
    public static final c0 f898e;

    /* renamed from: f  reason: collision with root package name */
    public static final c0 f899f;

    /* renamed from: g  reason: collision with root package name */
    public static final c0 f900g;

    /* renamed from: h  reason: collision with root package name */
    public static final c0 f901h;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ c0[] f902i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, d2.c0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, d2.c0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, d2.c0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, d2.c0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, d2.c0] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, d2.c0] */
    static {
        ?? r02 = new Enum("Initial", 0);
        c = r02;
        ?? r12 = new Enum("Starting", 1);
        f897d = r12;
        ?? r32 = new Enum("Open", 2);
        f898e = r32;
        ?? r5 = new Enum("Healthy", 3);
        f899f = r5;
        ?? r7 = new Enum("Error", 4);
        f900g = r7;
        ?? r9 = new Enum("Backoff", 5);
        f901h = r9;
        f902i = new c0[]{r02, r12, r32, r5, r7, r9};
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f902i.clone();
    }
}
