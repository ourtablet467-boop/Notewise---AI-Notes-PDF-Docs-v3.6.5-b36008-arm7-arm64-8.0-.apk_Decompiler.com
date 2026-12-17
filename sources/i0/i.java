package i0;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Window.OnFrameMetricsAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m9.m f22688a;

    public i(m9.m mVar) {
        this.f22688a = mVar;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i11) {
        m9.m mVar = this.f22688a;
        if ((mVar.f28669c & 1) != 0) {
            SparseIntArray sparseIntArray = ((SparseIntArray[]) mVar.f28670d)[0];
            long metric = frameMetrics.getMetric(8);
            if (sparseIntArray != null) {
                int i12 = (int) ((500000 + metric) / 1000000);
                if (metric >= 0) {
                    sparseIntArray.put(i12, sparseIntArray.get(i12) + 1);
                }
            }
        }
    }
}
