package com.vivo.trackpredictor.core;

import a2.b;
import android.content.Context;
import com.vivo.trackpredictor.utils.CommonUtils;
import com.vivo.trackpredictor.utils.HwPoint;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class TrackPredCore {
    private String TAG;
    private HwPoint pred;
    private float[] res;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static class SingleHolder {
        public static final TrackPredCore instance = new TrackPredCore();

        private SingleHolder() {
        }
    }

    static {
        try {
            System.loadLibrary("track_prediction");
        } catch (UnsatisfiedLinkError e10) {
            e10.getMessage();
        }
    }

    public static TrackPredCore getInstance() {
        return SingleHolder.instance;
    }

    private native int initial(String str, String str2);

    private native float[] predict(int i11, float f10, float f11, int i12, float f12, int i13);

    public HwPoint doPredict(List<HwPoint> list, int i11) {
        if (i11 != 1 && i11 != 2) {
            HwPoint hwPoint = (HwPoint) b.d(1, list);
            this.pred.setPointX(hwPoint.getPointX());
            this.pred.setPointY(hwPoint.getPointY());
            return this.pred;
        }
        int i12 = 0;
        while (i12 < list.size()) {
            HwPoint hwPoint2 = list.get(i12);
            int i13 = i11;
            this.res = predict(hwPoint2.getPointTime(), hwPoint2.getPointX(), hwPoint2.getPointY(), hwPoint2.getActionCode(), hwPoint2.getPointPressure(), i13);
            i12++;
            i11 = i13;
        }
        this.pred.setPointX(this.res[0]);
        this.pred.setPointY(this.res[1]);
        return this.pred;
    }

    public boolean init(Context context) throws Throwable {
        String str = context.getCacheDir() + "/optparam1130_best.cfg";
        String str2 = context.getCacheDir() + "/optparam240_12.cfg";
        try {
            CommonUtils.copyAssetResource2File(context, "optparam1130_best.cfg", str);
            CommonUtils.copyAssetResource2File(context, "optparam240_12.cfg", str2);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return initial(str, str2) == 0;
    }

    public native void release();

    private TrackPredCore() {
        this.TAG = "trackPredictionSDK";
        this.res = new float[2];
        this.pred = new HwPoint();
    }

    public HwPoint doPredict(HwPoint hwPoint, int i11) {
        if (i11 != 1 && i11 != 2) {
            this.pred.setPointX(hwPoint.getPointX());
            this.pred.setPointY(hwPoint.getPointY());
            return this.pred;
        }
        float[] fArrPredict = predict(hwPoint.getPointTime(), hwPoint.getPointX(), hwPoint.getPointY(), hwPoint.getActionCode(), hwPoint.getPointPressure(), i11);
        this.res = fArrPredict;
        this.pred.setPointX(fArrPredict[0]);
        this.pred.setPointY(this.res[1]);
        return this.pred;
    }
}
