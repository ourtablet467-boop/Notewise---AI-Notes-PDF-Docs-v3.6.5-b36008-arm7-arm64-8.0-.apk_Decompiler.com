package am;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import at.w0;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.huawei.hms.mlsdk.objects.internal.client.GQfX.kcUYe;
import com.yygg.note.app.note.NotePagesOverlayView;
import com.yygg.note.app.note.ai.magicselect.AIMagicSelectView;
import com.yygg.note.app.note.toolbox.ruler.RulerContainerView;
import com.yygg.note.app.note.zoom.DocumentZoomView;
import com.yygg.note.app.shared.ui.FlashcardView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f459b;

    public /* synthetic */ m(Object obj, int i11) {
        this.f458a = i11;
        this.f459b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f458a) {
            case 11:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f459b;
                actionBarOverlayLayout.f616x = null;
                actionBarOverlayLayout.k = false;
                break;
            case 12:
                ((DocumentZoomView) this.f459b).f15352r = null;
                break;
            case 13:
                ko.p pVar = (ko.p) this.f459b;
                ((DocumentZoomView) pVar.f26614c).setInteractionState(pw.m.f35902b);
                pVar.f26616e = null;
                break;
            case 14:
                ((sb.a) this.f459b).d();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f458a) {
            case 21:
                super.onAnimationRepeat(animator);
                yb.t tVar = (yb.t) this.f459b;
                tVar.f46164g = (tVar.f46164g + 1) % tVar.f46163f.f46053e.length;
                tVar.f46165h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f458a) {
            case 13:
                ((DocumentZoomView) ((ko.p) this.f459b).f26614c).setInteractionState(pw.m.f35906f);
                return;
            case 14:
                ((sb.a) this.f459b).f(animator);
                return;
            case 15:
                sb.m mVar = (sb.m) this.f459b;
                mVar.f39230s.a(0, false);
                mVar.f39229r = 2;
                mVar.f39224m = animator;
                return;
            case 19:
                x5.e eVar = (x5.e) this.f459b;
                ArrayList arrayList = new ArrayList(eVar.f45027f);
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((yb.c) arrayList.get(i11)).b(eVar);
                }
                return;
        }
        super.onAnimationStart(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f458a) {
            case 0:
                Intrinsics.checkNotNullParameter(animator, kcUYe.zSoCRrVMdOeDZFA);
                super.onAnimationEnd(animator);
                ((h) this.f459b).invoke();
                break;
            case 1:
                RulerContainerView rulerContainerView = (RulerContainerView) this.f459b;
                rulerContainerView.f15283y = false;
                if (rulerContainerView.E == 0.0f || rulerContainerView.D == 0.0f) {
                    uv.t tVar = rulerContainerView.f15267h;
                    if (tVar != null) {
                        tVar.L();
                    }
                } else {
                    rulerContainerView.g(true);
                }
                break;
            case 2:
                ((HideBottomViewOnScrollBehavior) this.f459b).f8763l = null;
                break;
            case 3:
                ((HideViewOnScrollBehavior) this.f459b).f8773l = null;
                break;
            case 4:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f459b;
                sideSheetBehavior.x(5);
                WeakReference weakReference = sideSheetBehavior.f9101q;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) sideSheetBehavior.f9101q.get()).requestLayout();
                }
                break;
            case 5:
                AIMagicSelectView aIMagicSelectView = (AIMagicSelectView) this.f459b;
                int i11 = 1;
                if (!aIMagicSelectView.f15090y) {
                    if (!aIMagicSelectView.f15091z) {
                        i11 = 5;
                    }
                    aIMagicSelectView.C = i11;
                    aIMagicSelectView.a();
                    aIMagicSelectView.invalidate();
                } else if (aIMagicSelectView.a()) {
                    aIMagicSelectView.c();
                    Runnable runnable = aIMagicSelectView.A;
                    if (runnable != null) {
                        runnable.run();
                        aIMagicSelectView.A = null;
                    }
                } else {
                    aIMagicSelectView.C = 1;
                    aIMagicSelectView.f15069c.reset();
                    aIMagicSelectView.invalidate();
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                fc.e eVar = (fc.e) this.f459b;
                ViewGroup viewGroupI = ub.r.i(eVar);
                ViewOverlay overlay = viewGroupI == null ? null : viewGroupI.getOverlay();
                if (overlay != null) {
                    ArrayList arrayList = eVar.f19198m;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        overlay.remove((lc.a) obj);
                    }
                }
                break;
            case 7:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f459b;
                bottomSheetBehavior.K(5);
                WeakReference weakReference2 = bottomSheetBehavior.f8811v0;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) bottomSheetBehavior.f8811v0.get()).requestLayout();
                }
                break;
            case 8:
                jc.j jVar = (jc.j) this.f459b;
                jVar.p();
                jVar.f25009r.start();
                break;
            case 9:
                FlashcardView flashcardView = (FlashcardView) this.f459b;
                flashcardView.f15474f = false;
                flashcardView.f15470b.setAlpha(1.0f);
                flashcardView.f15470b.setTranslationY(0.0f);
                flashcardView.f15470b.setTranslationX(0.0f);
                flashcardView.f15470b.setRotation(0.0f);
                flashcardView.f15470b.removeAllViews();
                FrameLayout frameLayout = flashcardView.f15470b;
                FrameLayout frameLayout2 = flashcardView.f15471c;
                flashcardView.f15470b = frameLayout2;
                flashcardView.f15471c = frameLayout;
                frameLayout2.setScaleX(1.0f);
                flashcardView.f15470b.setScaleY(1.0f);
                flashcardView.f15470b.setAlpha(1.0f);
                break;
            case 10:
                ((ExpandableTransformationBehavior) this.f459b).f9222c = null;
                break;
            case 11:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f459b;
                actionBarOverlayLayout.f616x = null;
                actionBarOverlayLayout.k = false;
                break;
            case 12:
                ((DocumentZoomView) this.f459b).f15352r = null;
                break;
            case 13:
                ko.p pVar = (ko.p) this.f459b;
                ((DocumentZoomView) pVar.f26614c).setInteractionState(pw.m.f35902b);
                ((DocumentZoomView) pVar.f26614c).W();
                pVar.f26616e = null;
                break;
            case 14:
                ((sb.a) this.f459b).e();
                break;
            case 15:
                sb.m mVar = (sb.m) this.f459b;
                mVar.f39229r = 0;
                mVar.f39224m = null;
                break;
            case 16:
                ((w5.u) this.f459b).p();
                animator.removeListener(this);
                break;
            case 17:
                wb.f fVar = (wb.f) this.f459b;
                fVar.f44149b.setTranslationY(0.0f);
                fVar.b(0.0f);
                break;
            case 18:
                View view = (View) this.f459b;
                if (view != null) {
                    view.setVisibility(0);
                }
                break;
            case 19:
                x5.e eVar2 = (x5.e) this.f459b;
                ArrayList arrayList2 = new ArrayList(eVar2.f45027f);
                int size2 = arrayList2.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    ((yb.c) arrayList2.get(i13)).a(eVar2);
                }
                break;
            case 20:
                w0 w0Var = ((NotePagesOverlayView) this.f459b).f15056d;
                w0Var.f1607d.execute(new at.b0(w0Var, 0));
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }
}
