package c3;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class f implements j3.e {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f503a;

    /* renamed from: b  reason: collision with root package name */
    public final int f504b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    public f(FlutterJNI flutterJNI, int i5) {
        this.f503a = flutterJNI;
        this.f504b = i5;
    }

    @Override // j3.e
    public final void a(ByteBuffer byteBuffer) {
        if (this.c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i5 = this.f504b;
        FlutterJNI flutterJNI = this.f503a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i5);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i5, byteBuffer, byteBuffer.position());
        }
    }
}
