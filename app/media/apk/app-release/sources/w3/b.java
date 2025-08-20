package w3;

import android.content.Context;
import v3.a1;
import v3.b1;
import v3.e0;
/* loaded from: classes.dex */
public final class b extends e0 {

    /* renamed from: a  reason: collision with root package name */
    public final b1 f3381a;

    /* renamed from: b  reason: collision with root package name */
    public Context f3382b;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:15:0x0030
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    static {
        /*
            java.lang.String r0 = "AndroidChannelBuilder"
            java.lang.Class<y3.j> r1 = y3.j.class
            java.lang.Class<v3.c1> r2 = v3.c1.class
            java.lang.Class r1 = r1.asSubclass(r2)     // Catch: java.lang.ClassCastException -> L2c
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L25
            java.lang.reflect.Constructor r1 = r1.getConstructor(r3)     // Catch: java.lang.Exception -> L25
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L25
            java.lang.Object r1 = r1.newInstance(r2)     // Catch: java.lang.Exception -> L25
            v3.c1 r1 = (v3.c1) r1     // Catch: java.lang.Exception -> L25
            boolean r1 = r1.b()
            if (r1 != 0) goto L34
            java.lang.String r1 = "OkHttpChannelProvider.isAvailable() returned false"
            android.util.Log.w(r0, r1)
            goto L34
        L25:
            r1 = move-exception
            java.lang.String r2 = "Failed to construct OkHttpChannelProvider"
        L28:
            android.util.Log.w(r0, r2, r1)
            goto L34
        L2c:
            r1 = move-exception
            java.lang.String r2 = "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider"
            goto L28
        L30:
            r1 = move-exception
            java.lang.String r2 = "Failed to find OkHttpChannelProvider"
            goto L28
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.b.<clinit>():void");
    }

    public b(b1 b1Var) {
        this.f3381a = b1Var;
    }

    @Override // v3.d0, v3.b1
    public final a1 a() {
        return new a(this.f3381a.a(), this.f3382b);
    }

    @Override // v3.d0
    public final b1 d() {
        return this.f3381a;
    }
}
