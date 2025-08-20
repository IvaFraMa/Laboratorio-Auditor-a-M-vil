package com.google.protobuf;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum EF6 uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: d  reason: collision with root package name */
    public static final b0 f654d;

    /* renamed from: e  reason: collision with root package name */
    public static final b0 f655e;

    /* renamed from: f  reason: collision with root package name */
    public static final b0[] f656f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ b0[] f657g;
    public final int c;
    /* JADX INFO: Fake field, exist only in values array */
    b0 EF6;

    static {
        s0 s0Var = s0.DOUBLE;
        b0 b0Var = new b0("DOUBLE", 0, 0, 1, s0Var);
        s0 s0Var2 = s0.FLOAT;
        b0 b0Var2 = new b0("FLOAT", 1, 1, 1, s0Var2);
        s0 s0Var3 = s0.LONG;
        b0 b0Var3 = new b0("INT64", 2, 2, 1, s0Var3);
        b0 b0Var4 = new b0("UINT64", 3, 3, 1, s0Var3);
        s0 s0Var4 = s0.INT;
        b0 b0Var5 = new b0("INT32", 4, 4, 1, s0Var4);
        b0 b0Var6 = new b0("FIXED64", 5, 5, 1, s0Var3);
        b0 b0Var7 = new b0("FIXED32", 6, 6, 1, s0Var4);
        s0 s0Var5 = s0.BOOLEAN;
        b0 b0Var8 = new b0("BOOL", 7, 7, 1, s0Var5);
        s0 s0Var6 = s0.STRING;
        b0 b0Var9 = new b0("STRING", 8, 8, 1, s0Var6);
        s0 s0Var7 = s0.MESSAGE;
        b0 b0Var10 = new b0("MESSAGE", 9, 9, 1, s0Var7);
        s0 s0Var8 = s0.BYTE_STRING;
        b0 b0Var11 = new b0("BYTES", 10, 10, 1, s0Var8);
        b0 b0Var12 = new b0("UINT32", 11, 11, 1, s0Var4);
        s0 s0Var9 = s0.ENUM;
        b0 b0Var13 = new b0("ENUM", 12, 12, 1, s0Var9);
        b0 b0Var14 = new b0("SFIXED32", 13, 13, 1, s0Var4);
        b0 b0Var15 = new b0("SFIXED64", 14, 14, 1, s0Var3);
        b0 b0Var16 = new b0("SINT32", 15, 15, 1, s0Var4);
        b0 b0Var17 = new b0("SINT64", 16, 16, 1, s0Var3);
        b0 b0Var18 = new b0("GROUP", 17, 17, 1, s0Var7);
        b0 b0Var19 = new b0("DOUBLE_LIST", 18, 18, 2, s0Var);
        b0 b0Var20 = new b0("FLOAT_LIST", 19, 19, 2, s0Var2);
        b0 b0Var21 = new b0("INT64_LIST", 20, 20, 2, s0Var3);
        b0 b0Var22 = new b0("UINT64_LIST", 21, 21, 2, s0Var3);
        b0 b0Var23 = new b0("INT32_LIST", 22, 22, 2, s0Var4);
        b0 b0Var24 = new b0("FIXED64_LIST", 23, 23, 2, s0Var3);
        b0 b0Var25 = new b0("FIXED32_LIST", 24, 24, 2, s0Var4);
        b0 b0Var26 = new b0("BOOL_LIST", 25, 25, 2, s0Var5);
        b0 b0Var27 = new b0("STRING_LIST", 26, 26, 2, s0Var6);
        b0 b0Var28 = new b0("MESSAGE_LIST", 27, 27, 2, s0Var7);
        b0 b0Var29 = new b0("BYTES_LIST", 28, 28, 2, s0Var8);
        b0 b0Var30 = new b0("UINT32_LIST", 29, 29, 2, s0Var4);
        b0 b0Var31 = new b0("ENUM_LIST", 30, 30, 2, s0Var9);
        b0 b0Var32 = new b0("SFIXED32_LIST", 31, 31, 2, s0Var4);
        b0 b0Var33 = new b0("SFIXED64_LIST", 32, 32, 2, s0Var3);
        b0 b0Var34 = new b0("SINT32_LIST", 33, 33, 2, s0Var4);
        b0 b0Var35 = new b0("SINT64_LIST", 34, 34, 2, s0Var3);
        b0 b0Var36 = new b0("DOUBLE_LIST_PACKED", 35, 35, 3, s0Var);
        f654d = b0Var36;
        b0 b0Var37 = new b0("FLOAT_LIST_PACKED", 36, 36, 3, s0Var2);
        b0 b0Var38 = new b0("INT64_LIST_PACKED", 37, 37, 3, s0Var3);
        b0 b0Var39 = new b0("UINT64_LIST_PACKED", 38, 38, 3, s0Var3);
        b0 b0Var40 = new b0("INT32_LIST_PACKED", 39, 39, 3, s0Var4);
        b0 b0Var41 = new b0("FIXED64_LIST_PACKED", 40, 40, 3, s0Var3);
        b0 b0Var42 = new b0("FIXED32_LIST_PACKED", 41, 41, 3, s0Var4);
        b0 b0Var43 = new b0("BOOL_LIST_PACKED", 42, 42, 3, s0Var5);
        b0 b0Var44 = new b0("UINT32_LIST_PACKED", 43, 43, 3, s0Var4);
        b0 b0Var45 = new b0("ENUM_LIST_PACKED", 44, 44, 3, s0Var9);
        b0 b0Var46 = new b0("SFIXED32_LIST_PACKED", 45, 45, 3, s0Var4);
        b0 b0Var47 = new b0("SFIXED64_LIST_PACKED", 46, 46, 3, s0Var3);
        b0 b0Var48 = new b0("SINT32_LIST_PACKED", 47, 47, 3, s0Var4);
        b0 b0Var49 = new b0("SINT64_LIST_PACKED", 48, 48, 3, s0Var3);
        f655e = b0Var49;
        f657g = new b0[]{b0Var, b0Var2, b0Var3, b0Var4, b0Var5, b0Var6, b0Var7, b0Var8, b0Var9, b0Var10, b0Var11, b0Var12, b0Var13, b0Var14, b0Var15, b0Var16, b0Var17, b0Var18, b0Var19, b0Var20, b0Var21, b0Var22, b0Var23, b0Var24, b0Var25, b0Var26, b0Var27, b0Var28, b0Var29, b0Var30, b0Var31, b0Var32, b0Var33, b0Var34, b0Var35, b0Var36, b0Var37, b0Var38, b0Var39, b0Var40, b0Var41, b0Var42, b0Var43, b0Var44, b0Var45, b0Var46, b0Var47, b0Var48, b0Var49, new b0("GROUP_LIST", 49, 49, 2, s0Var7), new b0("MAP", 50, 50, 4, s0.VOID)};
        b0[] values = values();
        f656f = new b0[values.length];
        for (b0 b0Var50 : values) {
            f656f[b0Var50.c] = b0Var50;
        }
    }

    public b0(String str, int i5, int i6, int i7, s0 s0Var) {
        this.c = i6;
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 1 || i8 == 3) {
            s0Var.getClass();
        }
        if (i7 == 1) {
            s0Var.ordinal();
        }
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f657g.clone();
    }

    public final int a() {
        return this.c;
    }
}
