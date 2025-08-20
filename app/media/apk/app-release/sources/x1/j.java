package x1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {
    public static final j c;

    /* renamed from: d  reason: collision with root package name */
    public static final j f3448d;

    /* renamed from: e  reason: collision with root package name */
    public static final j f3449e;

    /* renamed from: f  reason: collision with root package name */
    public static final j f3450f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ j[] f3451g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [x1.j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x1.j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [x1.j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [x1.j, java.lang.Enum] */
    static {
        ?? r02 = new Enum("REMOVED", 0);
        c = r02;
        ?? r12 = new Enum("ADDED", 1);
        f3448d = r12;
        ?? r32 = new Enum("MODIFIED", 2);
        f3449e = r32;
        ?? r5 = new Enum("METADATA", 3);
        f3450f = r5;
        f3451g = new j[]{r02, r12, r32, r5};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f3451g.clone();
    }
}
