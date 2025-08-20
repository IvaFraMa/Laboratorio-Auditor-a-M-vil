package j3;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public class r implements l {

    /* renamed from: a  reason: collision with root package name */
    public static final r f1845a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f1846b;
    public static final Charset c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, j3.r] */
    static {
        f1846b = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        c = Charset.forName("UTF8");
    }

    public static final void b(int i5, ByteBuffer byteBuffer) {
        int position = byteBuffer.position() % i5;
        if (position != 0) {
            byteBuffer.position((byteBuffer.position() + i5) - position);
        }
    }

    public static final int d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            int i5 = byteBuffer.get() & 255;
            return i5 < 254 ? i5 : i5 == 254 ? byteBuffer.getChar() : byteBuffer.getInt();
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public static final void g(q qVar, int i5) {
        int size = qVar.size() % i5;
        if (size != 0) {
            for (int i6 = 0; i6 < i5 - size; i6++) {
                qVar.write(0);
            }
        }
    }

    public static final void h(q qVar, int i5) {
        if (f1846b) {
            qVar.write(i5);
            qVar.write(i5 >>> 8);
            qVar.write(i5 >>> 16);
            i5 >>>= 24;
        } else {
            qVar.write(i5 >>> 24);
            qVar.write(i5 >>> 16);
            qVar.write(i5 >>> 8);
        }
        qVar.write(i5);
    }

    public static final void i(q qVar, long j5) {
        if (f1846b) {
            qVar.write((byte) j5);
            qVar.write((byte) (j5 >>> 8));
            qVar.write((byte) (j5 >>> 16));
            qVar.write((byte) (j5 >>> 24));
            qVar.write((byte) (j5 >>> 32));
            qVar.write((byte) (j5 >>> 40));
            qVar.write((byte) (j5 >>> 48));
            j5 >>>= 56;
        } else {
            qVar.write((byte) (j5 >>> 56));
            qVar.write((byte) (j5 >>> 48));
            qVar.write((byte) (j5 >>> 40));
            qVar.write((byte) (j5 >>> 32));
            qVar.write((byte) (j5 >>> 24));
            qVar.write((byte) (j5 >>> 16));
            qVar.write((byte) (j5 >>> 8));
        }
        qVar.write((byte) j5);
    }

    public static final void j(q qVar, int i5) {
        if (i5 < 254) {
            qVar.write(i5);
        } else if (i5 <= 65535) {
            qVar.write(254);
            if (f1846b) {
                qVar.write(i5);
                i5 >>>= 8;
            } else {
                qVar.write(i5 >>> 8);
            }
            qVar.write(i5);
        } else {
            qVar.write(255);
            h(qVar, i5);
        }
    }

    @Override // j3.l
    public final Object a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object e6 = e(byteBuffer);
        if (byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return e6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, j3.q] */
    @Override // j3.l
    public final ByteBuffer c(Object obj) {
        if (obj == null) {
            return null;
        }
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        k(byteArrayOutputStream, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    public final Object e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return f(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public Object f(byte b6, ByteBuffer byteBuffer) {
        Object bigInteger;
        int d6;
        int d7;
        int[] iArr;
        int position;
        int i5;
        int[] iArr2;
        int[] iArr3;
        Charset charset = c;
        int i6 = 0;
        switch (b6) {
            case 0:
                return null;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                return Integer.valueOf(byteBuffer.getInt());
            case 4:
                return Long.valueOf(byteBuffer.getLong());
            case 5:
                byte[] bArr = new byte[d(byteBuffer)];
                byteBuffer.get(bArr);
                bigInteger = new BigInteger(new String(bArr, charset), 16);
                break;
            case 6:
                b(8, byteBuffer);
                return Double.valueOf(byteBuffer.getDouble());
            case 7:
                byte[] bArr2 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr2);
                bigInteger = new String(bArr2, charset);
                break;
            case 8:
                byte[] bArr3 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr3);
                return bArr3;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                d6 = d(byteBuffer);
                int[] iArr4 = new int[d6];
                b(4, byteBuffer);
                byteBuffer.asIntBuffer().get(iArr4);
                iArr3 = iArr4;
                position = byteBuffer.position();
                i5 = d6 * 4;
                iArr2 = iArr3;
                byteBuffer.position(i5 + position);
                return iArr2;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                d7 = d(byteBuffer);
                long[] jArr = new long[d7];
                b(8, byteBuffer);
                byteBuffer.asLongBuffer().get(jArr);
                iArr = jArr;
                position = byteBuffer.position();
                i5 = d7 * 8;
                iArr2 = iArr;
                byteBuffer.position(i5 + position);
                return iArr2;
            case 11:
                d7 = d(byteBuffer);
                double[] dArr = new double[d7];
                b(8, byteBuffer);
                byteBuffer.asDoubleBuffer().get(dArr);
                iArr = dArr;
                position = byteBuffer.position();
                i5 = d7 * 8;
                iArr2 = iArr;
                byteBuffer.position(i5 + position);
                return iArr2;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                int d8 = d(byteBuffer);
                ArrayList arrayList = new ArrayList(d8);
                while (i6 < d8) {
                    arrayList.add(e(byteBuffer));
                    i6++;
                }
                return arrayList;
            case 13:
                int d9 = d(byteBuffer);
                HashMap hashMap = new HashMap();
                while (i6 < d9) {
                    hashMap.put(e(byteBuffer), e(byteBuffer));
                    i6++;
                }
                return hashMap;
            case 14:
                d6 = d(byteBuffer);
                float[] fArr = new float[d6];
                b(4, byteBuffer);
                byteBuffer.asFloatBuffer().get(fArr);
                iArr3 = fArr;
                position = byteBuffer.position();
                i5 = d6 * 4;
                iArr2 = iArr3;
                byteBuffer.position(i5 + position);
                return iArr2;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
        return bigInteger;
    }

    public void k(q qVar, Object obj) {
        int i5;
        int i6 = 0;
        if (obj != null && !obj.equals(null)) {
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    i5 = 1;
                } else {
                    i5 = 2;
                }
                qVar.write(i5);
                return;
            }
            boolean z5 = obj instanceof Number;
            Charset charset = c;
            if (z5) {
                if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                    if (obj instanceof Long) {
                        qVar.write(4);
                        i(qVar, ((Long) obj).longValue());
                        return;
                    } else if (!(obj instanceof Float) && !(obj instanceof Double)) {
                        if (obj instanceof BigInteger) {
                            qVar.write(5);
                            byte[] bytes = ((BigInteger) obj).toString(16).getBytes(charset);
                            j(qVar, bytes.length);
                            qVar.write(bytes, 0, bytes.length);
                            return;
                        }
                        throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
                    } else {
                        qVar.write(6);
                        g(qVar, 8);
                        i(qVar, Double.doubleToLongBits(((Number) obj).doubleValue()));
                        return;
                    }
                }
                qVar.write(3);
                h(qVar, ((Number) obj).intValue());
                return;
            } else if (obj instanceof CharSequence) {
                qVar.write(7);
                byte[] bytes2 = obj.toString().getBytes(charset);
                j(qVar, bytes2.length);
                qVar.write(bytes2, 0, bytes2.length);
                return;
            } else if (obj instanceof byte[]) {
                qVar.write(8);
                byte[] bArr = (byte[]) obj;
                j(qVar, bArr.length);
                qVar.write(bArr, 0, bArr.length);
                return;
            } else if (obj instanceof int[]) {
                qVar.write(9);
                int[] iArr = (int[]) obj;
                j(qVar, iArr.length);
                g(qVar, 4);
                int length = iArr.length;
                while (i6 < length) {
                    h(qVar, iArr[i6]);
                    i6++;
                }
                return;
            } else if (obj instanceof long[]) {
                qVar.write(10);
                long[] jArr = (long[]) obj;
                j(qVar, jArr.length);
                g(qVar, 8);
                int length2 = jArr.length;
                while (i6 < length2) {
                    i(qVar, jArr[i6]);
                    i6++;
                }
                return;
            } else if (obj instanceof double[]) {
                qVar.write(11);
                double[] dArr = (double[]) obj;
                j(qVar, dArr.length);
                g(qVar, 8);
                int length3 = dArr.length;
                while (i6 < length3) {
                    i(qVar, Double.doubleToLongBits(dArr[i6]));
                    i6++;
                }
                return;
            } else if (obj instanceof List) {
                qVar.write(12);
                List<Object> list = (List) obj;
                j(qVar, list.size());
                for (Object obj2 : list) {
                    k(qVar, obj2);
                }
                return;
            } else if (obj instanceof Map) {
                qVar.write(13);
                Map map = (Map) obj;
                j(qVar, map.size());
                for (Map.Entry entry : map.entrySet()) {
                    k(qVar, entry.getKey());
                    k(qVar, entry.getValue());
                }
                return;
            } else if (obj instanceof float[]) {
                qVar.write(14);
                float[] fArr = (float[]) obj;
                j(qVar, fArr.length);
                g(qVar, 4);
                int length4 = fArr.length;
                while (i6 < length4) {
                    h(qVar, Float.floatToIntBits(fArr[i6]));
                    i6++;
                }
                return;
            } else {
                throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass() + "'");
            }
        }
        qVar.write(0);
    }
}
