package x9;

import com.google.common.util.concurrent.p0;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadFactory f45107c = Executors.defaultThreadFactory();

    public a(String str) {
        this.f45106b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f45107c.newThread(new p0(4, runnable));
        threadNewThread.setName(this.f45106b);
        return threadNewThread;
    }
}
