package o7;

import com.google.common.util.concurrent.p0;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31632b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f31632b) {
            case 0:
                return new Thread(new p0(1, runnable), "glide-active-resources");
            default:
                return new s0.i(runnable);
        }
    }
}
