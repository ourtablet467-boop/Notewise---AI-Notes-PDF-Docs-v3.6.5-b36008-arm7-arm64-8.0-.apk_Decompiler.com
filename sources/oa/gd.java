package oa;

import android.os.Handler;
import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class gd {
    public static final void a(Handler handler, Integer num, Runnable runnable) {
        Intrinsics.checkNotNullParameter(handler, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        handler.postAtTime(runnable, num, SystemClock.uptimeMillis());
    }
}
