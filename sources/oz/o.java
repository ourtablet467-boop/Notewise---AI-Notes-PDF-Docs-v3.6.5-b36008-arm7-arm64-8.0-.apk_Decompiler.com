package oz;

import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f33700a = (long) (((double) ViewConfiguration.getDoubleTapTimeout()) * 1.5d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f33701b = 0;

    public static double a(MotionEvent motionEvent) {
        return Build.VERSION.SDK_INT >= 34 ? motionEvent.getEventTimeNanos() / 1000000.0d : motionEvent.getEventTime();
    }

    public static double b(MotionEvent motionEvent, int i11) {
        return Build.VERSION.SDK_INT >= 34 ? motionEvent.getHistoricalEventTimeNanos(i11) / 1000000.0d : motionEvent.getHistoricalEventTime(i11);
    }

    public static int c(MotionEvent motionEvent, int i11) {
        if (motionEvent.getPointerCount() > 0 && i11 >= 0) {
            return i11 >= motionEvent.getPointerCount() ? motionEvent.getPointerCount() - 1 : i11;
        }
        return 0;
    }

    public static boolean d(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 3 || motionEvent.getAction() == 3) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 33 && (motionEvent.getFlags() & 32) != 0;
    }

    public static boolean e(MotionEvent motionEvent) {
        for (int i11 = 0; i11 < motionEvent.getPointerCount(); i11++) {
            if (motionEvent.getToolType(c(motionEvent, i11)) == 2) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(MotionEvent motionEvent, int i11) {
        return motionEvent.getToolType(c(motionEvent, i11)) == 2 || motionEvent.getToolType(c(motionEvent, i11)) == 4;
    }
}
