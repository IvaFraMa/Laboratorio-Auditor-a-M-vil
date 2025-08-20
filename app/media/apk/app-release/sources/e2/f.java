package e2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {
    public static final f c;

    /* renamed from: d  reason: collision with root package name */
    public static final f f1065d;

    /* renamed from: e  reason: collision with root package name */
    public static final f f1066e;

    /* renamed from: f  reason: collision with root package name */
    public static final f f1067f;

    /* renamed from: g  reason: collision with root package name */
    public static final f f1068g;

    /* renamed from: h  reason: collision with root package name */
    public static final f f1069h;

    /* renamed from: i  reason: collision with root package name */
    public static final f f1070i;

    /* renamed from: j  reason: collision with root package name */
    public static final f f1071j;

    /* renamed from: k  reason: collision with root package name */
    public static final f f1072k;

    /* renamed from: l  reason: collision with root package name */
    public static final f f1073l;

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ f[] f1074m;
    /* JADX INFO: Fake field, exist only in values array */
    f EF0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, e2.f] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, e2.f] */
    static {
        Enum r02 = new Enum("ALL", 0);
        ?? r12 = new Enum("LISTEN_STREAM_IDLE", 1);
        c = r12;
        ?? r32 = new Enum("LISTEN_STREAM_CONNECTION_BACKOFF", 2);
        f1065d = r32;
        ?? r5 = new Enum("WRITE_STREAM_IDLE", 3);
        f1066e = r5;
        ?? r7 = new Enum("WRITE_STREAM_CONNECTION_BACKOFF", 4);
        f1067f = r7;
        ?? r9 = new Enum("HEALTH_CHECK_TIMEOUT", 5);
        f1068g = r9;
        ?? r11 = new Enum("ONLINE_STATE_TIMEOUT", 6);
        f1069h = r11;
        ?? r13 = new Enum("GARBAGE_COLLECTION", 7);
        f1070i = r13;
        ?? r15 = new Enum("RETRY_TRANSACTION", 8);
        f1071j = r15;
        ?? r14 = new Enum("CONNECTIVITY_ATTEMPT_TIMER", 9);
        f1072k = r14;
        ?? r122 = new Enum("INDEX_BACKFILL", 10);
        f1073l = r122;
        f1074m = new f[]{r02, r12, r32, r5, r7, r9, r11, r13, r15, r14, r122};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f1074m.clone();
    }
}
