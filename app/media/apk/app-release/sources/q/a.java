package q;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import m2.h2;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2455a;

    /* renamed from: b  reason: collision with root package name */
    public final v f2456b;
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public int f2457d;

    public a(v vVar) {
        vVar.getClass();
        this.f2455a = new ArrayList();
        this.f2457d = -1;
        this.f2456b = vVar;
    }

    public final void a(x xVar) {
        this.f2455a.add(xVar);
        xVar.c = 0;
        xVar.f2506d = 0;
        xVar.f2507e = 0;
        xVar.f2508f = 0;
    }

    public final int b(boolean z5) {
        if (!this.c) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new b0());
                c("  ", printWriter, true);
                printWriter.close();
            }
            this.c = true;
            v vVar = this.f2456b;
            this.f2457d = -1;
            if (z5) {
                synchronized (vVar.f2499a) {
                    if (!z5) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                }
                return this.f2457d;
            }
            vVar.getClass();
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
        throw new IllegalStateException("commit already called");
    }

    public final void c(String str, PrintWriter printWriter, boolean z5) {
        String str2;
        if (z5) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(this.f2457d);
            printWriter.print(" mCommitted=");
            printWriter.println(this.c);
        }
        if (this.f2455a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f2455a.size();
        for (int i5 = 0; i5 < size; i5++) {
            x xVar = (x) this.f2455a.get(i5);
            switch (xVar.f2504a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + xVar.f2504a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i5);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(xVar.f2505b);
            if (z5) {
                if (xVar.c != 0 || xVar.f2506d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(xVar.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(xVar.f2506d));
                }
                if (xVar.f2507e != 0 || xVar.f2508f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(xVar.f2507e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(xVar.f2508f));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f2457d >= 0) {
            sb.append(" #");
            sb.append(this.f2457d);
        }
        sb.append("}");
        return sb.toString();
    }
}
