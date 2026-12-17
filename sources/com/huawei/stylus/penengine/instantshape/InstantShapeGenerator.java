package com.huawei.stylus.penengine.instantshape;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import com.huawei.penkit.impl.manager.forming.OpenFormingManager;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class InstantShapeGenerator {
    private OpenFormingManager mFormingManager;

    public InstantShapeGenerator(Context context) {
        this.mFormingManager = new OpenFormingManager(context);
    }

    public void destroy() {
        OpenFormingManager openFormingManager = this.mFormingManager;
        if (openFormingManager != null) {
            openFormingManager.destroy();
        }
        this.mFormingManager = null;
    }

    public int getCurveType() {
        OpenFormingManager openFormingManager = this.mFormingManager;
        if (openFormingManager == null) {
            return 0;
        }
        return openFormingManager.getCurveType();
    }

    public Path getPath() {
        OpenFormingManager openFormingManager = this.mFormingManager;
        return openFormingManager == null ? new Path() : openFormingManager.getPath();
    }

    public Path getPathFromString(String str, float f10) {
        if (str == null || str.length() == 0) {
            return new Path();
        }
        OpenFormingManager openFormingManager = this.mFormingManager;
        return openFormingManager == null ? new Path() : openFormingManager.getFormedShapePathFromString(str, f10);
    }

    public String getStringResult() {
        OpenFormingManager openFormingManager = this.mFormingManager;
        return openFormingManager == null ? "" : openFormingManager.getFormedShapeStringResult();
    }

    public void notifyViewSizeChange(int i11, int i12) {
        OpenFormingManager openFormingManager = this.mFormingManager;
        if (openFormingManager == null) {
            return;
        }
        openFormingManager.notifyViewSizeChange(i11, i12);
    }

    public void processTouchEvent(MotionEvent motionEvent) {
        OpenFormingManager openFormingManager = this.mFormingManager;
        if (openFormingManager == null) {
            return;
        }
        openFormingManager.processFormingEvent(motionEvent);
    }

    public void setStopTime(int i11) {
        OpenFormingManager openFormingManager = this.mFormingManager;
        if (openFormingManager == null) {
            return;
        }
        openFormingManager.setStopTime(i11);
    }
}
