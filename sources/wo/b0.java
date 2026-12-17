package wo;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xo.z f44306b;

    public b0(xo.z zVar, Uri uri, Throwable th2) {
        super(String.format("Failed to convert file from %s, %s, due to reason %s", uri, zVar.name(), th2), th2);
        this.f44306b = zVar;
    }

    public b0(xo.z zVar, Uri uri) {
        super(String.format("Failed to convert file from %s, %s", uri, zVar.name()));
        this.f44306b = zVar;
    }
}
