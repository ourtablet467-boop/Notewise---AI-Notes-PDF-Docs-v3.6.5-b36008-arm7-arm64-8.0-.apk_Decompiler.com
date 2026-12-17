package com.miui.penengine.estimate;

import android.content.Context;
import ii.d;
import java.util.List;
import li.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiStrokeEstimate {
    private static final String TAG = "MiuiStrokeEstimate";

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized int getEstimateEvent(List<MiuiMotionEventInfo> list, List<MiuiMotionEventInfo> list2) {
        try {
            c cVar = d.f23379s;
            if (cVar == null) {
                return -1;
            }
            return cVar.g(list, list2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean isFeatureEnable(Context context) {
        try {
            c cVar = d.f23379s;
            if (cVar == null) {
                return false;
            }
            boolean zA = cVar.a();
            if (zA) {
                cVar.b(context);
            }
            return zA;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void setRefreshRate(float f10) {
        try {
            c cVar = d.f23379s;
            if (cVar != null) {
                cVar.d(f10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
