package androidx.lifecycle;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class l {
    public static final l c;

    /* renamed from: d  reason: collision with root package name */
    public static final l f275d;

    /* renamed from: e  reason: collision with root package name */
    public static final l f276e;

    /* renamed from: f  reason: collision with root package name */
    public static final l f277f;

    /* renamed from: g  reason: collision with root package name */
    public static final l f278g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ l[] f279h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    static {
        ?? r02 = new Enum("DESTROYED", 0);
        c = r02;
        ?? r12 = new Enum("INITIALIZED", 1);
        f275d = r12;
        ?? r32 = new Enum("CREATED", 2);
        f276e = r32;
        ?? r5 = new Enum("STARTED", 3);
        f277f = r5;
        ?? r7 = new Enum("RESUMED", 4);
        f278g = r7;
        f279h = new l[]{r02, r12, r32, r5, r7};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f279h.clone();
    }
}
