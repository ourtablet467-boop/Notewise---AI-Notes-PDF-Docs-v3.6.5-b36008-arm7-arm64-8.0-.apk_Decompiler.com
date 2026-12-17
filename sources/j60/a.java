package j60;

import com.huawei.hms.network.embedded.b8;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f24887d;

    public /* synthetic */ a(String str, boolean z5, int i11) {
        this.f24885b = i11;
        this.f24886c = str;
        this.f24887d = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i11 = this.f24885b;
        boolean z5 = this.f24887d;
        String str = this.f24886c;
        switch (i11) {
            case 0:
                TimeZone timeZone = _UtilJvmKt.f32867a;
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z5);
                return thread;
            default:
                return b8.a(str, z5, runnable);
        }
    }
}
