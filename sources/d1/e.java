package d1;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public abstract int clampViewPositionHorizontal(View view, int i11, int i12);

    public abstract int clampViewPositionVertical(View view, int i11, int i12);

    public int getOrderedChildIndex(int i11) {
        return i11;
    }

    public int getViewHorizontalDragRange(View view) {
        return 0;
    }

    public int getViewVerticalDragRange(View view) {
        return 0;
    }

    public void onEdgeDragStarted(int i11, int i12) {
    }

    public boolean onEdgeLock(int i11) {
        return false;
    }

    public void onEdgeTouched(int i11, int i12) {
    }

    public void onViewCaptured(View view, int i11) {
    }

    public void onViewDragStateChanged(int i11) {
    }

    public void onViewPositionChanged(View view, int i11, int i12, int i13, int i14) {
    }

    public abstract void onViewReleased(View view, float f10, float f11);

    public abstract boolean tryCaptureView(View view, int i11);
}
