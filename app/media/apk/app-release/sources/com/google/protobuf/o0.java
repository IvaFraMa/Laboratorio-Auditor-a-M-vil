package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public abstract class o0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f724a;

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f725b;
    public static final ByteBuffer c;

    static {
        Charset.forName("US-ASCII");
        f724a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f725b = bArr;
        c = ByteBuffer.wrap(bArr);
        r.f(bArr, 0, 0, false);
    }

    public static int a(long j5) {
        return (int) (j5 ^ (j5 >>> 32));
    }
}
