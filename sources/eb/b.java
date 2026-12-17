package eb;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.yygg.note.app.R;
import java.util.WeakHashMap;
import jc.m;
import o.b0;
import o.e;
import oz.s;
import u00.f;
import v0.f0;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18025c;

    public /* synthetic */ b(Object obj, int i11) {
        this.f18024b = i11;
        this.f18025c = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }

    private final void f(View view) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i11 = this.f18024b;
        Object obj = this.f18025c;
        switch (i11) {
            case 2:
                m mVar = (m) obj;
                AccessibilityManager accessibilityManager = mVar.f25030u;
                if (mVar.f25031v != null && accessibilityManager != null && mVar.isAttachedToWindow()) {
                    accessibilityManager.addTouchExplorationStateChangeListener(mVar.f25031v);
                }
            case 0:
            case 1:
                break;
            case 5:
                s sVar = (s) obj;
                sVar.h(view.getRootView());
                sVar.a();
                sVar.g();
            case 3:
            case 4:
                break;
            case 6:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = q0.f41885a;
                f0.c(view2);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        AccessibilityManager accessibilityManager3;
        switch (this.f18024b) {
            case 0:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) this.f18025c;
                a aVar = hideBottomViewOnScrollBehavior.f8761i;
                if (aVar != null && (accessibilityManager = hideBottomViewOnScrollBehavior.f8760h) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(aVar);
                    hideBottomViewOnScrollBehavior.f8761i = null;
                }
                return;
            case 1:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) this.f18025c;
                a aVar2 = hideViewOnScrollBehavior.f8766d;
                if (aVar2 != null && (accessibilityManager2 = hideViewOnScrollBehavior.f8765c) != null) {
                    accessibilityManager2.removeTouchExplorationStateChangeListener(aVar2);
                    hideViewOnScrollBehavior.f8766d = null;
                }
                return;
            case 2:
                m mVar = (m) this.f18025c;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = mVar.f25031v;
                if (touchExplorationStateChangeListener != null && (accessibilityManager3 = mVar.f25030u) != null) {
                    accessibilityManager3.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                }
                return;
            case 3:
                e eVar = (e) this.f18025c;
                ViewTreeObserver viewTreeObserver = eVar.f31156y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        eVar.f31156y = view.getViewTreeObserver();
                    }
                    eVar.f31156y.removeGlobalOnLayoutListener(eVar.f31142j);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 4:
                b0 b0Var = (b0) this.f18025c;
                ViewTreeObserver viewTreeObserver2 = b0Var.f31126p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        b0Var.f31126p = view.getViewTreeObserver();
                    }
                    b0Var.f31126p.removeGlobalOnLayoutListener(b0Var.f31121j);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 5:
                ((s) this.f18025c).d();
                return;
            case 6:
                break;
            default:
                f.f((TextView) this.f18025c);
                view.removeOnAttachStateChangeListener(this);
                view.setTag(R.id.markwon_drawables_scheduler, null);
                break;
        }
    }
}
