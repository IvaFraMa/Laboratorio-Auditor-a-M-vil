package a;

import a0.h;
import a2.l;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import f.e;
import g1.j;
import h4.i;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.net.ProxySelector;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import m2.a2;
import m2.h2;
import s.c;
import u.d;
import v3.f1;
/* loaded from: classes.dex */
public class a implements d, j0, f1, j {

    /* renamed from: a  reason: collision with root package name */
    public final int f0a;

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void e(Activity activity, k kVar) {
        i.g(activity, "activity");
        i.g(kVar, "event");
        if (activity instanceof r) {
            t e6 = ((r) activity).e();
            if (e6 instanceof t) {
                e6.e(kVar);
            }
        }
    }

    public static e g(Context context, String[] strArr, String str, j0.d dVar) {
        String[] m5 = m(context);
        int length = m5.length;
        int i5 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i5 >= length) {
                return null;
            }
            String str2 = m5[i5];
            int i6 = 0;
            while (true) {
                int i7 = i6 + 1;
                if (i6 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i6 = i7;
                }
            }
            if (zipFile != null) {
                int i8 = 0;
                while (true) {
                    int i9 = i8 + 1;
                    if (i8 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c = File.separatorChar;
                            sb.append(c);
                            sb.append(str3);
                            sb.append(c);
                            sb.append(str);
                            String sb2 = sb.toString();
                            dVar.getClass();
                            j0.d.c("Looking for %s in APK %s...", sb2, str2);
                            ZipEntry entry = zipFile.getEntry(sb2);
                            if (entry != null) {
                                return new e(zipFile, 4, entry);
                            }
                        }
                        i8 = i9;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i5++;
        }
    }

    public static String[] h(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c = File.separatorChar;
        sb.append(c);
        sb.append("([^\\");
        sb.append(c);
        sb.append("]*)");
        sb.append(c);
        sb.append(str);
        Pattern compile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(str2), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(entries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static String i(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    public static a0.j j(String str) {
        String group;
        String str2;
        if (str != null && !w4.d.K(str)) {
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (matcher.matches() && (group = matcher.group(1)) != null) {
                int parseInt = Integer.parseInt(group);
                String group2 = matcher.group(2);
                if (group2 != null) {
                    int parseInt2 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    if (group3 != null) {
                        int parseInt3 = Integer.parseInt(group3);
                        if (matcher.group(4) != null) {
                            str2 = matcher.group(4);
                        } else {
                            str2 = "";
                        }
                        i.f(str2, "description");
                        return new a0.j(parseInt, parseInt2, parseInt3, str2);
                    }
                }
            }
        }
        return null;
    }

    public static String[] m(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public static a0.i n(Object obj, int i5) {
        int i6 = h.f14a;
        a0.a aVar = a0.a.f1a;
        i.g(obj, "<this>");
        l.r(i5, "verificationMode");
        return new a0.i(obj, i5, aVar);
    }

    @Override // androidx.lifecycle.j0
    public i0 a(Class cls) {
        switch (this.f0a) {
            case 0:
                throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
            default:
                return new t.a();
        }
    }

    @Override // androidx.lifecycle.j0
    public i0 b(Class cls, c cVar) {
        switch (this.f0a) {
            case 0:
                return new h0();
            default:
                return a(cls);
        }
    }

    @Override // u.d
    public void d() {
        switch (this.f0a) {
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                return;
        }
    }

    @Override // u.d
    public void f(int i5, Object obj) {
        String str;
        switch (this.f0a) {
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return;
            default:
                switch (i5) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    default:
                        str = "";
                        break;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i5 != 6 && i5 != 7 && i5 != 8) {
                    Log.d("ProfileInstaller", str);
                    return;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    return;
                }
        }
    }

    @Override // g1.j
    public Object get() {
        switch (this.f0a) {
            case 0:
                return new Object();
            default:
                return ProxySelector.getDefault();
        }
    }

    public void k(boolean z5) {
    }

    public void l(boolean z5) {
    }

    public /* synthetic */ a(int i5) {
        this.f0a = i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i5, int i6) {
        this(1);
        this.f0a = i5;
        switch (i5) {
            case 2:
                this(2);
                return;
            case 3:
                this(3);
                return;
            case 4:
            case 5:
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 13:
            case 14:
            default:
                return;
            case 6:
                this(6);
                return;
            case 7:
                this(7);
                return;
            case 8:
                this(8);
                return;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                this(9);
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                this(10);
                return;
            case 11:
                this(11);
                return;
            case 15:
                this(15);
                return;
            case 16:
                this(16);
                return;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                this(17);
                return;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                this(18);
                return;
            case 19:
                this(19);
                return;
            case 20:
                this(20);
                return;
            case 21:
                this(21);
                return;
            case 22:
                this(22);
                return;
            case 23:
                this(23);
                return;
            case 24:
                this(24);
                return;
            case 25:
                this(25);
                return;
        }
    }
}
