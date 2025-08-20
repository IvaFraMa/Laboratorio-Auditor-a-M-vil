package i3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {
    public static final c c;

    /* renamed from: d  reason: collision with root package name */
    public static final c f1469d;

    /* renamed from: e  reason: collision with root package name */
    public static final c f1470e;

    /* renamed from: f  reason: collision with root package name */
    public static final c f1471f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ c[] f1472g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i3.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i3.c] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, i3.c] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, i3.c] */
    static {
        ?? r02 = new Enum("DETACHED", 0);
        c = r02;
        ?? r12 = new Enum("RESUMED", 1);
        f1469d = r12;
        ?? r32 = new Enum("INACTIVE", 2);
        f1470e = r32;
        Enum r5 = new Enum("HIDDEN", 3);
        ?? r7 = new Enum("PAUSED", 4);
        f1471f = r7;
        f1472g = new c[]{r02, r12, r32, r5, r7};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1472g.clone();
    }
}
