package eb;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f18022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0.b f18023c;

    public /* synthetic */ a(g0.b bVar, View view, int i11) {
        this.f18021a = i11;
        this.f18023c = bVar;
        this.f18022b = view;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z5) {
        switch (this.f18021a) {
            case 0:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) this.f18023c;
                if (z5 && hideBottomViewOnScrollBehavior.k == 1) {
                    hideBottomViewOnScrollBehavior.w(this.f18022b);
                }
                break;
            default:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) this.f18023c;
                if (z5 && hideViewOnScrollBehavior.k == 1) {
                    hideViewOnScrollBehavior.x(this.f18022b);
                }
                break;
        }
    }
}
