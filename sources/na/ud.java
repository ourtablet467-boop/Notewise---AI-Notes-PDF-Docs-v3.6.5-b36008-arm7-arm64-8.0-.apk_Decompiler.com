package na;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud {
    public static void a() {
        if (Looper.getMainLooper().isCurrentThread()) {
            Looper.getMainLooper().getThread().getUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), new RuntimeException("This method should not be called on main thread"));
        }
    }
}
