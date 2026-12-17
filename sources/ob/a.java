package ob;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dialog f32513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32516e;

    public a(Dialog dialog, Rect rect) {
        this.f32513b = dialog;
        this.f32514c = rect.left;
        this.f32515d = rect.top;
        this.f32516e = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f32514c;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f32515d;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i11 = this.f32516e;
            motionEventObtain.setLocation((-i11) - 1, (-i11) - 1);
        }
        view.performClick();
        return this.f32513b.onTouchEvent(motionEventObtain);
    }
}
