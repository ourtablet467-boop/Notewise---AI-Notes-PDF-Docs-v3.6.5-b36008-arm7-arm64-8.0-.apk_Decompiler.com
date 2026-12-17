package s2;

import android.media.metrics.LogSessionId;
import android.os.Build;
import oz.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f38909c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f38911b;

    static {
        new j("");
        f38909c = new j("preload");
    }

    public j(String str) {
        this.f38910a = str;
        this.f38911b = Build.VERSION.SDK_INT >= 31 ? new v() : null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized LogSessionId a() {
        v vVar;
        try {
            vVar = this.f38911b;
            vVar.getClass();
        } catch (Throwable th2) {
            throw th2;
        }
        return (LogSessionId) vVar.f33744c;
    }
}
