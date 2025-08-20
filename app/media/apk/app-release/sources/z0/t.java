package z0;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.maps.GoogleMapOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public s f4409a;

    /* renamed from: b  reason: collision with root package name */
    public Bundle f4410b;
    public LinkedList c;

    /* renamed from: e  reason: collision with root package name */
    public final ViewGroup f4412e;

    /* renamed from: f  reason: collision with root package name */
    public final Context f4413f;

    /* renamed from: g  reason: collision with root package name */
    public l0.j f4414g;

    /* renamed from: h  reason: collision with root package name */
    public final GoogleMapOptions f4415h;

    /* renamed from: d  reason: collision with root package name */
    public final l0.j f4411d = new l0.j(6, this);

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f4416i = new ArrayList();

    public t(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
        this.f4412e = viewGroup;
        this.f4413f = context;
        this.f4415h = googleMapOptions;
    }

    public static void a(FrameLayout frameLayout) {
        l0.d dVar = l0.d.f1891d;
        Context context = frameLayout.getContext();
        int b6 = dVar.b(context, l0.e.f1892a);
        String c = o0.n.c(context, b6);
        String b7 = o0.n.b(context, b6);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(c);
        linearLayout.addView(textView);
        Intent a6 = dVar.a(context, b6, null);
        if (a6 != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(b7);
            linearLayout.addView(button);
            button.setOnClickListener(new u0.d(context, a6));
        }
    }

    public final void b(Bundle bundle, u0.f fVar) {
        if (this.f4409a != null) {
            fVar.a();
            return;
        }
        if (this.c == null) {
            this.c = new LinkedList();
        }
        this.c.add(fVar);
        if (bundle != null) {
            Bundle bundle2 = this.f4410b;
            if (bundle2 == null) {
                this.f4410b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        l0.j jVar = this.f4411d;
        this.f4414g = jVar;
        if (jVar != null && this.f4409a == null) {
            try {
                Context context = this.f4413f;
                synchronized (o.class) {
                    o.c(context, 0, null);
                }
                a1.q f6 = h4.i.E(this.f4413f, 0).f(new u0.b(this.f4413f), this.f4415h);
                if (f6 != null) {
                    this.f4414g.G(new s(this.f4412e, f6));
                    Iterator it = this.f4416i.iterator();
                    while (it.hasNext()) {
                        this.f4409a.a((s3.i) it.next());
                    }
                    this.f4416i.clear();
                }
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            } catch (l0.f unused) {
            }
        }
    }
}
