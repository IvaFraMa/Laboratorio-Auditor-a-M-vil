package q2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import b1.n;
import com.google.android.gms.maps.model.LatLng;
import java.util.Map;
import n0.k;
/* loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final f f2541a;

    /* renamed from: b  reason: collision with root package name */
    public final n f2542b;
    public final LatLng c;

    /* renamed from: d  reason: collision with root package name */
    public final LatLng f2543d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2544e;

    /* renamed from: f  reason: collision with root package name */
    public r2.b f2545f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ i f2546g;

    public c(i iVar, f fVar, LatLng latLng, LatLng latLng2) {
        this.f2546g = iVar;
        this.f2541a = fVar;
        this.f2542b = fVar.f2558a;
        this.c = latLng;
        this.f2543d = latLng2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f2544e) {
            i iVar = this.f2546g;
            k kVar = iVar.f2578j;
            n nVar = this.f2542b;
            kVar.b(nVar);
            iVar.f2581m.b(nVar);
            r2.a aVar = (r2.a) ((Map) this.f2545f.c).get(nVar);
            if (aVar != null && aVar.f2625a.remove(nVar)) {
                g.k kVar2 = aVar.f2626b;
                ((Map) kVar2.c).remove(nVar);
                kVar2.n(nVar);
            }
        }
        this.f2541a.f2559b = this.f2543d;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LatLng latLng;
        n nVar;
        LatLng latLng2 = this.f2543d;
        if (latLng2 == null || (latLng = this.c) == null || (nVar = this.f2542b) == null) {
            return;
        }
        float animatedFraction = valueAnimator.getAnimatedFraction();
        double d6 = latLng2.c;
        double d7 = latLng.c;
        double d8 = animatedFraction;
        double d9 = ((d6 - d7) * d8) + d7;
        double d10 = latLng2.f629d - latLng.f629d;
        if (Math.abs(d10) > 180.0d) {
            d10 -= Math.signum(d10) * 360.0d;
        }
        nVar.f(new LatLng(d9, (d10 * d8) + latLng.f629d));
    }
}
