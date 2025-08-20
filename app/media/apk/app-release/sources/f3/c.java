package f3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {
    public static final c c;

    /* renamed from: d  reason: collision with root package name */
    public static final c f1269d;

    /* renamed from: e  reason: collision with root package name */
    public static final c f1270e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ c[] f1271f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f3.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f3.c] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, f3.c] */
    static {
        ?? r02 = new Enum("CLIP_RECT", 0);
        c = r02;
        ?? r12 = new Enum("CLIP_RRECT", 1);
        f1269d = r12;
        Enum r32 = new Enum("CLIP_PATH", 2);
        ?? r5 = new Enum("TRANSFORM", 3);
        f1270e = r5;
        f1271f = new c[]{r02, r12, r32, r5, new Enum("OPACITY", 4)};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1271f.clone();
    }
}
