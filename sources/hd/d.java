package hd;

import android.os.Handler;
import android.os.Looper;
import i8.l;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d f22214c = new d(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22215b;

    public /* synthetic */ d(int i11) {
        this.f22215b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f22215b) {
            case 0:
                runnable.run();
                break;
            case 1:
                l.f().post(runnable);
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                new Thread(runnable).start();
                break;
            case 4:
                runnable.run();
                break;
            default:
                new Handler(Looper.getMainLooper()).post(runnable);
                break;
        }
    }
}
