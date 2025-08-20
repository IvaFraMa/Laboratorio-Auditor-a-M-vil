package w2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.example.proyectomovilesii.R;
import com.google.maps.android.ui.RotationLayout;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3372a;

    /* renamed from: b  reason: collision with root package name */
    public final ViewGroup f3373b;
    public final RotationLayout c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3374d;

    public b(Context context) {
        this.f3372a = context;
        a aVar = new a(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.amu_text_bubble, (ViewGroup) null);
        this.f3373b = viewGroup;
        RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
        this.c = rotationLayout;
        this.f3374d = (TextView) rotationLayout.findViewById(R.id.amu_text);
        aVar.c = -1;
        a(aVar);
        TextView textView = this.f3374d;
        if (textView != null) {
            textView.setTextAppearance(context, 2131558409);
        }
    }

    public final void a(Drawable drawable) {
        ViewGroup viewGroup = this.f3373b;
        viewGroup.setBackgroundDrawable(drawable);
        if (drawable == null) {
            viewGroup.setPadding(0, 0, 0, 0);
            return;
        }
        Rect rect = new Rect();
        drawable.getPadding(rect);
        viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }
}
