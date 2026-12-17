package p;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r1 f33942c;

    public /* synthetic */ q1(r1 r1Var, int i11) {
        this.f33941b = i11;
        this.f33942c = r1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33941b) {
            case 0:
                ViewParent parent = this.f33942c.f33950e.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                r1 r1Var = this.f33942c;
                r1Var.a();
                View view = r1Var.f33950e;
                if (view.isEnabled()) {
                    if (!view.isLongClickable() && r1Var.c()) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        view.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                        r1Var.f33953h = true;
                    }
                }
                break;
        }
    }
}
