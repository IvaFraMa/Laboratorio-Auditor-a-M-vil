package com.google.protobuf;

import java.io.IOException;
/* loaded from: classes.dex */
public class q0 extends IOException {
    public boolean c;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.q0, java.io.IOException] */
    public static q0 a() {
        return new IOException("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.q0, java.io.IOException] */
    public static q0 b() {
        return new IOException("Protocol message contained an invalid tag (zero).");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.q0, java.io.IOException] */
    public static q0 c() {
        return new IOException("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.p0, java.io.IOException] */
    public static p0 d() {
        return new IOException("Protocol message tag had invalid wire type.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.q0, java.io.IOException] */
    public static q0 e() {
        return new IOException("CodedInputStream encountered a malformed varint.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.q0, java.io.IOException] */
    public static q0 f() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.q0, java.io.IOException] */
    public static q0 g() {
        return new IOException("Failed to parse the message.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.q0, java.io.IOException] */
    public static q0 h() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
