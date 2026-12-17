package com.huawei.stylus.penengine.estimate;

import com.huawei.penkit.impl.estimate.HwStrokeEstimateImpl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class HwStrokeEstimate {
    private static final String HW_STROKE_ESTIMATE_IMPL = "com.huawei.penkit.impl.estimate.HwStrokeEstimateImpl";
    private static final int RET_ERROR = -1;
    private static final String TAG = "PenKit-HwStrokeEstimate";
    private static IHwStrokeEstimate sEstimate;

    static {
        try {
            Class.forName(HW_STROKE_ESTIMATE_IMPL);
            if (sEstimate == null) {
                sEstimate = new HwStrokeEstimateImpl();
            }
        } catch (ClassNotFoundException unused) {
        }
    }

    private HwStrokeEstimate() {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized int getEstimateEvent(IHwRecycleQueue iHwRecycleQueue, List<HwMotionEventInfo> list) {
        try {
            IHwStrokeEstimate iHwStrokeEstimate = sEstimate;
            if (iHwStrokeEstimate == null) {
                return -1;
            }
            return iHwStrokeEstimate.getEstimateEvent(iHwRecycleQueue, list);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean isFeatureEnable() {
        try {
            IHwStrokeEstimate iHwStrokeEstimate = sEstimate;
            if (iHwStrokeEstimate == null) {
                return false;
            }
            return iHwStrokeEstimate.isFeatureEnable();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void setRefreshRate(float f10) {
        try {
            IHwStrokeEstimate iHwStrokeEstimate = sEstimate;
            if (iHwStrokeEstimate != null) {
                iHwStrokeEstimate.setRefreshRate(f10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
