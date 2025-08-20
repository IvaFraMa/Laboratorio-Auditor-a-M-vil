package w4;

import h4.i;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f3383a;

    static {
        Charset forName = Charset.forName("UTF-8");
        i.f(forName, "forName(...)");
        f3383a = forName;
        i.f(Charset.forName("UTF-16"), "forName(...)");
        i.f(Charset.forName("UTF-16BE"), "forName(...)");
        i.f(Charset.forName("UTF-16LE"), "forName(...)");
        i.f(Charset.forName("US-ASCII"), "forName(...)");
        i.f(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
