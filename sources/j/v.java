package j;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import na.n0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v extends ContentFrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ x f24332j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, n.c cVar) {
        super(cVar, null);
        this.f24332j = xVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f24332j.x(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x8 = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            if (x8 >= -5) {
                if (y7 >= -5) {
                    if (x8 <= getWidth() + 5) {
                        if (y7 > getHeight() + 5) {
                        }
                    }
                }
            }
            x xVar = this.f24332j;
            xVar.v(xVar.C(0), true);
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i11) {
        setBackgroundDrawable(n0.a(getContext(), i11));
    }
}
