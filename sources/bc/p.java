package bc;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.search.SearchBar;
import com.yygg.note.app.note.overview.NoteOverviewDialogFragment;
import com.yygg.note.app.shared.ui.ScanAnimationView;
import com.yygg.note.app.shared.ui.ShimmerView;
import com.yygg.note.app.shared.ui.loading.SixDotLoadingIndicatorView;
import com.yygg.note.app.shared.ui.loading.ThreeDotLoadingIndicatorView;
import java.time.Duration;
import java.util.ArrayList;
import t6.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2643b;

    public /* synthetic */ p(Object obj, int i11) {
        this.f2642a = i11;
        this.f2643b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f2642a;
        cs.e eVar = cs.e.f15669b;
        Object obj = this.f2643b;
        switch (i11) {
            case 0:
                ((l.a) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ((ub.e) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                s sVar = (s) obj;
                ((EditText) sVar.k).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((SearchBar) sVar.f2663p).getTextView().setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((ImageButton) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                com.onesignal.inAppMessages.internal.display.impl.j.animateViewColor$lambda$0((View) obj, valueAnimator);
                break;
            case 5:
                cs.a aVar = (cs.a) obj;
                aVar.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                aVar.f15661m.accept(eVar);
                break;
            case 6:
                pf.p pVar = (pf.p) obj;
                ((Paint) pVar.f35392c).setAlpha(Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * 76.5f));
                ((cs.b) pVar.f35394e).accept(eVar);
                break;
            case 7:
                fc.e eVar2 = (fc.e) obj;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = eVar2.f19198m;
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    lc.a aVar2 = (lc.a) obj2;
                    aVar2.f27634t0 = fFloatValue;
                    aVar2.f27635u0 = fFloatValue;
                    aVar2.f27638x0 = bb.a.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
                    aVar2.invalidateSelf();
                }
                eVar2.postInvalidateOnAnimation();
                break;
            case 8:
                jb.c cVar = (jb.c) obj;
                cVar.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cVar.f24963j.setAlpha((int) (255.0f * fFloatValue2));
                cVar.f24976x = fFloatValue2;
                break;
            case 9:
                jc.j jVar = (jc.j) obj;
                jVar.getClass();
                jVar.f25036d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 10:
                ScanAnimationView scanAnimationView = (ScanAnimationView) obj;
                Duration duration = ScanAnimationView.k;
                scanAnimationView.getClass();
                scanAnimationView.f15509j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scanAnimationView.invalidate();
                break;
            case 11:
                ShimmerView shimmerView = (ShimmerView) obj;
                int i13 = ShimmerView.f15520r;
                shimmerView.getClass();
                shimmerView.f15530l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                shimmerView.invalidate();
                break;
            case 12:
                SixDotLoadingIndicatorView sixDotLoadingIndicatorView = (SixDotLoadingIndicatorView) obj;
                int i14 = SixDotLoadingIndicatorView.k;
                sixDotLoadingIndicatorView.getClass();
                sixDotLoadingIndicatorView.f15560i = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sixDotLoadingIndicatorView.invalidate();
                break;
            case 13:
                ThreeDotLoadingIndicatorView threeDotLoadingIndicatorView = (ThreeDotLoadingIndicatorView) obj;
                int i15 = ThreeDotLoadingIndicatorView.k;
                threeDotLoadingIndicatorView.getClass();
                threeDotLoadingIndicatorView.f15569i = ((Integer) valueAnimator.getAnimatedValue()).intValue() % 3;
                threeDotLoadingIndicatorView.invalidate();
                break;
            case 14:
                t4.e eVar3 = (t4.e) obj;
                eVar3.getClass();
                eVar3.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eVar3.invalidate(eVar3.f39778b);
                break;
            case 15:
                t tVar = (t) obj;
                t6.a aVar3 = tVar.Z;
                if (aVar3 == null) {
                    aVar3 = t6.a.f39960b;
                }
                if (aVar3 != t6.a.f39961c) {
                    b7.b bVar = tVar.f40053p;
                    if (bVar != null) {
                        bVar.r(tVar.f40037c.a());
                    }
                } else {
                    tVar.invalidateSelf();
                }
                break;
            case 16:
                uv.b bVar2 = (uv.b) obj;
                bVar2.getClass();
                float animatedFraction = (valueAnimator.getAnimatedFraction() * 0.29999995f) + 1.0f;
                lo.o oVar = bVar2.f41629u;
                ((ImageView) oVar.f27997c).setScaleX(animatedFraction);
                ImageView imageView = (ImageView) oVar.f27997c;
                imageView.setScaleY(animatedFraction);
                imageView.setImageTintList(ColorStateList.valueOf(((Integer) valueAnimator.getAnimatedValue()).intValue()));
                break;
            case 17:
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) obj;
                clippableRoundedCornerLayout.a(clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom(), (float[]) valueAnimator.getAnimatedValue());
                break;
            case 18:
                NoteOverviewDialogFragment.B0((NoteOverviewDialogFragment) obj, valueAnimator);
                break;
            default:
                yb.l lVar = (yb.l) obj;
                lVar.f46110r.f46136e = lVar.f46115w.getInterpolation(lVar.f46114v.getAnimatedFraction());
                break;
        }
    }
}
