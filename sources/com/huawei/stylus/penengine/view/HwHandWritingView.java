package com.huawei.stylus.penengine.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.penkit.impl.kitpaint.HwHandWritingImpl;
import com.huawei.stylus.penengine.HwPenEngineManager;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class HwHandWritingView extends FrameLayout {
    private static final String TAG = "HwHandWritingView";
    private IHwHandWritingView mHandWritingView;
    private View mPaintView;
    private View mToolBox;

    public HwHandWritingView(Context context) {
        this(context, null);
    }

    public boolean canRedo() {
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        if (iHwHandWritingView != null) {
            return iHwHandWritingView.canRedo();
        }
        return false;
    }

    public boolean canUndo() {
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        if (iHwHandWritingView != null) {
            return iHwHandWritingView.canUndo();
        }
        return false;
    }

    public void clear() {
        this.mHandWritingView.clear();
    }

    public boolean clearStepChange() {
        IHwHandWritingView iHwHandWritingView;
        if (HwPenEngineManager.isApiLevelCompatible(2) && (iHwHandWritingView = this.mHandWritingView) != null) {
            iHwHandWritingView.clearStepChange();
            return true;
        }
        return false;
    }

    public boolean enableCanvasScale(boolean z5) {
        IHwHandWritingView iHwHandWritingView;
        if (HwPenEngineManager.isApiLevelCompatible(2) && (iHwHandWritingView = this.mHandWritingView) != null) {
            return iHwHandWritingView.enableCanvasScale(z5);
        }
        return false;
    }

    public final boolean enableDrag(boolean z5) {
        if (HwPenEngineManager.isApiLevelCompatible(2) && this.mToolBox != null) {
            IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
            return iHwHandWritingView != null && iHwHandWritingView.enableDrag(this, z5);
        }
        return false;
    }

    public boolean enableInstantShape(boolean z5) {
        IHwHandWritingView iHwHandWritingView;
        if (HwPenEngineManager.isApiLevelCompatible(2) && (iHwHandWritingView = this.mHandWritingView) != null) {
            return iHwHandWritingView.enableInstantShape(z5);
        }
        return false;
    }

    public boolean enableInstantTable(boolean z5) {
        IHwHandWritingView iHwHandWritingView;
        if (HwPenEngineManager.isApiLevelCompatible(2) && (iHwHandWritingView = this.mHandWritingView) != null) {
            return iHwHandWritingView.enableInstantTable(z5);
        }
        return false;
    }

    public boolean enablePencilTilt(boolean z5) {
        IHwHandWritingView iHwHandWritingView;
        if (HwPenEngineManager.isApiLevelCompatible(2) && (iHwHandWritingView = this.mHandWritingView) != null) {
            return iHwHandWritingView.enablePencilTilt(z5);
        }
        return false;
    }

    public Rect getContentRange() {
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        return (iHwHandWritingView == null || iHwHandWritingView.getContentRange() == null) ? new Rect() : this.mHandWritingView.getContentRange();
    }

    public void getThumbnail(Bitmap bitmap, RectF rectF) {
        this.mHandWritingView.getThumbnail(bitmap, rectF);
    }

    public Rect getVisibleRange() {
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        return iHwHandWritingView != null ? iHwHandWritingView.getVisibleRange() : new Rect();
    }

    public boolean isChanged() {
        return this.mHandWritingView.isChanged();
    }

    public boolean isEmpty() {
        return this.mHandWritingView.isEmpty();
    }

    public void load() {
        this.mHandWritingView.load();
    }

    public void redo() {
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        if (iHwHandWritingView != null) {
            iHwHandWritingView.redo();
        }
    }

    public boolean resetChangedState() {
        IHwHandWritingView iHwHandWritingView;
        if (HwPenEngineManager.isApiLevelCompatible(2) && (iHwHandWritingView = this.mHandWritingView) != null) {
            iHwHandWritingView.resetChangedState();
            return true;
        }
        return false;
    }

    public boolean save(String str) {
        return this.mHandWritingView.save(str);
    }

    public void setMaxPages(int i11) {
        this.mHandWritingView.setMaxPages(i11);
    }

    public boolean setPaintScrollable(boolean z5) {
        IHwHandWritingView iHwHandWritingView;
        if (HwPenEngineManager.isApiLevelCompatible(2) && (iHwHandWritingView = this.mHandWritingView) != null) {
            iHwHandWritingView.setPaintScrollable(z5);
            return true;
        }
        return false;
    }

    public void setPaintViewListener(IPaintViewListener iPaintViewListener) {
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        if (iHwHandWritingView != null) {
            iHwHandWritingView.setPaintViewListener(iPaintViewListener);
        }
    }

    public void setSupportFinger(boolean z5) {
        this.mHandWritingView.setSupportFinger(z5);
    }

    public void setToolType(int i11, int i12, int i13) {
        this.mHandWritingView.setToolType(i11, i12, i13);
    }

    public boolean setToolViewVisible(int i11, boolean z5) {
        if (!HwPenEngineManager.isApiLevelCompatible(2)) {
            return false;
        }
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        return iHwHandWritingView != null && iHwHandWritingView.setToolViewVisible(i11, z5);
    }

    public void undo() {
        IHwHandWritingView iHwHandWritingView = this.mHandWritingView;
        if (iHwHandWritingView != null) {
            iHwHandWritingView.undo();
        }
    }

    public HwHandWritingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean load(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                return this.mHandWritingView.load(file.getCanonicalPath());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public HwHandWritingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (this.mHandWritingView == null) {
            HwHandWritingImpl hwHandWritingImpl = new HwHandWritingImpl(context);
            this.mHandWritingView = hwHandWritingImpl;
            this.mPaintView = hwHandWritingImpl.initView(attributeSet, i11);
            this.mToolBox = this.mHandWritingView.initToolBox(attributeSet, i11);
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 81;
            addView(this.mPaintView, layoutParams);
            addView(this.mToolBox, layoutParams2);
            this.mHandWritingView.init();
        }
    }
}
