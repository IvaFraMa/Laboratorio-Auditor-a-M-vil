package q2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import b1.n;
import b1.o;
import com.example.proyectomovilesii.R;
import com.google.maps.android.ui.RotationLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n0.k;
import o.a0;
import s3.s;
import z0.m;
/* loaded from: classes.dex */
public class i implements a {

    /* renamed from: r  reason: collision with root package name */
    public static final int[] f2568r = {10, 20, 50, 100, 200, 500, 1000};

    /* renamed from: s  reason: collision with root package name */
    public static final DecelerateInterpolator f2569s = new DecelerateInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final m f2570a;

    /* renamed from: b  reason: collision with root package name */
    public final w2.b f2571b;
    public final o2.d c;

    /* renamed from: g  reason: collision with root package name */
    public final ShapeDrawable f2575g;

    /* renamed from: l  reason: collision with root package name */
    public Set f2580l;

    /* renamed from: n  reason: collision with root package name */
    public float f2582n;
    public s3.f p;

    /* renamed from: q  reason: collision with root package name */
    public s3.i f2584q;

    /* renamed from: f  reason: collision with root package name */
    public final ExecutorService f2574f = Executors.newSingleThreadExecutor();

    /* renamed from: h  reason: collision with root package name */
    public Set f2576h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i  reason: collision with root package name */
    public final SparseArray f2577i = new SparseArray();

    /* renamed from: j  reason: collision with root package name */
    public final k f2578j = new k(2);

    /* renamed from: k  reason: collision with root package name */
    public final int f2579k = 4;

    /* renamed from: m  reason: collision with root package name */
    public final k f2581m = new k(2);

    /* renamed from: o  reason: collision with root package name */
    public final h f2583o = new h(this);

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2572d = true;

    /* renamed from: e  reason: collision with root package name */
    public final long f2573e = 300;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.widget.TextView, w2.c, android.view.View] */
    public i(Context context, m mVar, o2.d dVar) {
        TextView textView;
        this.f2570a = mVar;
        float f6 = context.getResources().getDisplayMetrics().density;
        w2.b bVar = new w2.b(context);
        this.f2571b = bVar;
        ?? textView2 = new TextView(context);
        textView2.f3375a = 0;
        textView2.f3376b = 0;
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView2.setId(R.id.amu_text);
        int i5 = (int) (12.0f * f6);
        textView2.setPadding(i5, i5, i5, i5);
        RotationLayout rotationLayout = bVar.c;
        rotationLayout.removeAllViews();
        rotationLayout.addView(textView2);
        View findViewById = rotationLayout.findViewById(R.id.amu_text);
        if (findViewById instanceof TextView) {
            textView = (TextView) findViewById;
        } else {
            textView = null;
        }
        bVar.f3374d = textView;
        if (textView != null) {
            textView.setTextAppearance(context, 2131558411);
        }
        this.f2575g = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f2575g});
        int i6 = (int) (f6 * 3.0f);
        layerDrawable.setLayerInset(1, i6, i6, i6, i6);
        bVar.a(layerDrawable);
        this.c = dVar;
    }

    public static u2.a a(i iVar, ArrayList arrayList, u2.a aVar) {
        iVar.getClass();
        u2.a aVar2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int a6 = iVar.c.f2297d.f2431b.a();
            double d6 = a6 * a6;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                u2.a aVar3 = (u2.a) it.next();
                double d7 = aVar3.f3106a - aVar.f3106a;
                double d8 = aVar3.f3107b - aVar.f3107b;
                double d9 = (d8 * d8) + (d7 * d7);
                if (d9 < d6) {
                    aVar2 = aVar3;
                    d6 = d9;
                }
            }
        }
        return aVar2;
    }

    public final b1.b b(o2.a aVar) {
        String str;
        int c = aVar.c();
        int[] iArr = f2568r;
        if (c > iArr[0]) {
            int i5 = 0;
            while (true) {
                if (i5 < 6) {
                    int i6 = i5 + 1;
                    if (c < iArr[i6]) {
                        c = iArr[i5];
                        break;
                    }
                    i5 = i6;
                } else {
                    c = iArr[6];
                    break;
                }
            }
        }
        SparseArray sparseArray = this.f2577i;
        b1.b bVar = (b1.b) sparseArray.get(c);
        if (bVar == null) {
            Paint paint = this.f2575g.getPaint();
            float min = 300.0f - Math.min(c, 300.0f);
            paint.setColor(Color.HSVToColor(new float[]{((min * min) / 90000.0f) * 220.0f, 1.0f, 0.6f}));
            w2.b bVar2 = this.f2571b;
            TextView textView = bVar2.f3374d;
            if (textView != null) {
                textView.setTextAppearance(bVar2.f3372a, 2131558411);
            }
            if (c < iArr[0]) {
                str = String.valueOf(c);
            } else {
                str = c + "+";
            }
            TextView textView2 = bVar2.f3374d;
            if (textView2 != null) {
                textView2.setText(str);
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            ViewGroup viewGroup = bVar2.f3373b;
            viewGroup.measure(makeMeasureSpec, makeMeasureSpec);
            int measuredWidth = viewGroup.getMeasuredWidth();
            int measuredHeight = viewGroup.getMeasuredHeight();
            viewGroup.layout(0, 0, measuredWidth, measuredHeight);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(0);
            viewGroup.draw(new Canvas(createBitmap));
            b1.b w5 = t0.a.w(createBitmap);
            sparseArray.put(c, w5);
            return w5;
        }
        return bVar;
    }

    public final void c() {
        o2.d dVar = this.c;
        r2.a aVar = dVar.f2296b;
        aVar.f2628e = new o.k(10, this);
        aVar.c = new a0(9, this);
        aVar.f2627d = new b(this, 0);
        r2.a aVar2 = dVar.c;
        aVar2.f2628e = new b(this, 1);
        aVar2.c = new b(this, 2);
        aVar2.f2627d = new b(this, 3);
    }

    public void d(o2.b bVar, o oVar) {
        String str;
        o oVar2 = ((s) bVar).f2843a;
        String str2 = oVar2.f349d;
        if (str2 != null && (str = oVar2.f350e) != null) {
            oVar.f349d = str2;
            oVar.f350e = str;
        } else if (str2 != null) {
            oVar.f349d = str2;
        } else {
            String str3 = oVar2.f350e;
            if (str3 != null) {
                oVar.f349d = str3;
            }
        }
    }

    public void e(o2.b bVar, n nVar) {
    }
}
