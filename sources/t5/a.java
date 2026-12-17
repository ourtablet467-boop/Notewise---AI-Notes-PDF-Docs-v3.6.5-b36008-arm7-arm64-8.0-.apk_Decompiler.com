package t5;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import xt.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f39955e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f39957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f39958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f39959d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(String name, File file, boolean z5) {
        Lock lock;
        Intrinsics.checkNotNullParameter(name, "name");
        this.f39956a = z5;
        this.f39957b = file != null ? new File(file, c.c(name, ".lck")) : null;
        HashMap map = f39955e;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(name);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(name, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f39958c = lock;
    }

    public final void a(boolean z5) {
        this.f39958c.lock();
        if (z5) {
            File file = this.f39957b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f39959d = channel;
            } catch (IOException unused) {
                this.f39959d = null;
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f39959d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f39958c.unlock();
    }
}
