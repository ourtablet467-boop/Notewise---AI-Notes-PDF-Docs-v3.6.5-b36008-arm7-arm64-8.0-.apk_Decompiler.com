package gc;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import ub.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f20423c;

    public /* synthetic */ d(h hVar, int i11) {
        this.f20422b = i11;
        this.f20423c = hVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        int i11 = this.f20422b;
        h hVar = this.f20423c;
        switch (i11) {
            case 0:
                g gVar = hVar.f20450i;
                if (gVar != null) {
                    WindowManager windowManager = (WindowManager) hVar.f20449h.getSystemService("window");
                    if (Build.VERSION.SDK_INT >= 30) {
                        rect = v.a(windowManager);
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    int iHeight = rect.height();
                    int[] iArr = new int[2];
                    gVar.getLocationInWindow(iArr);
                    int height = (iHeight - (gVar.getHeight() + iArr[1])) + ((int) gVar.getTranslationY());
                    int i12 = hVar.f20456p;
                    if (height >= i12) {
                        hVar.f20457q = i12;
                    } else {
                        ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            c2.a aVar = h.f20437u;
                        } else {
                            int i13 = hVar.f20456p;
                            hVar.f20457q = i13;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i13 - height) + marginLayoutParams.bottomMargin;
                            gVar.requestLayout();
                        }
                    }
                }
                break;
            case 1:
                hVar.c();
                break;
            default:
                g gVar2 = hVar.f20450i;
                if (gVar2 != null) {
                    if (gVar2.getParent() != null) {
                        gVar2.setVisibility(0);
                    }
                    if (gVar2.getAnimationMode() != 1) {
                        int height2 = gVar2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = gVar2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        gVar2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(hVar.f20446e);
                        valueAnimator.setDuration(hVar.f20444c);
                        valueAnimator.addListener(new a(hVar, 1));
                        valueAnimator.addUpdateListener(new b(hVar, 2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(hVar.f20445d);
                        valueAnimatorOfFloat.addUpdateListener(new b(hVar, 0));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(hVar.f20447f);
                        valueAnimatorOfFloat2.addUpdateListener(new b(hVar, 1));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(hVar.f20442a);
                        animatorSet.addListener(new a(hVar, 3));
                        animatorSet.start();
                    }
                }
                break;
        }
    }
}
