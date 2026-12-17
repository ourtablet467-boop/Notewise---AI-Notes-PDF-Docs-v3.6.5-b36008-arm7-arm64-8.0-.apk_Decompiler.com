package com.huawei.stylus.penengine.estimate;

import com.huawei.penkit.impl.estimate.HwRecycleQueueImpl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class HwMotionEventQueue {
    private static final int RET_ERROR = -1;
    private static final String TAG = "PenKit-HwMotionEventQueue";
    private IHwRecycleQueue mRecycleQueue;

    public HwMotionEventQueue() {
        if (this.mRecycleQueue == null) {
            this.mRecycleQueue = new HwRecycleQueueImpl();
        }
    }

    public void clear() {
        IHwRecycleQueue iHwRecycleQueue = this.mRecycleQueue;
        if (iHwRecycleQueue != null) {
            iHwRecycleQueue.clear();
        }
    }

    public int fill(List<HwMotionEventInfo> list) {
        IHwRecycleQueue iHwRecycleQueue = this.mRecycleQueue;
        if (iHwRecycleQueue != null) {
            return iHwRecycleQueue.fill(list);
        }
        return -1;
    }

    public IHwRecycleQueue getQueue() {
        return this.mRecycleQueue;
    }
}
