package u;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f2959a;

    /* renamed from: b  reason: collision with root package name */
    public final d f2960b;
    public final byte[] c;

    /* renamed from: d  reason: collision with root package name */
    public final File f2961d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2962e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2963f = false;

    /* renamed from: g  reason: collision with root package name */
    public c[] f2964g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f2965h;

    public b(AssetManager assetManager, d.a aVar, d dVar, String str, File file) {
        this.f2959a = aVar;
        this.f2960b = dVar;
        this.f2962e = str;
        this.f2961d = file;
        int i5 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i5 >= 24 && i5 <= 34) {
            switch (i5) {
                case 24:
                case 25:
                    bArr = e.f2980h;
                    break;
                case 26:
                    bArr = e.f2979g;
                    break;
                case 27:
                    bArr = e.f2978f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = e.f2977e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = e.f2976d;
                    break;
            }
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e6) {
            String message = e6.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f2960b.d();
            }
            return null;
        }
    }

    public final void b(int i5, Serializable serializable) {
        this.f2959a.execute(new a(i5, 0, this, serializable));
    }
}
