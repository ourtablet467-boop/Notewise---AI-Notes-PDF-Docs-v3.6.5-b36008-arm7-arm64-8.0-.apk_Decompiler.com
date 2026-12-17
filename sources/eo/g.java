package eo;

import java.util.Locale;
import oa.bc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final px.d f18180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18181d;

    public g(long j11, String str, String str2, px.d dVar) {
        this.f18178a = str;
        this.f18179b = str2;
        this.f18181d = j11;
        this.f18180c = dVar;
    }

    public final String toString() {
        Locale.getDefault();
        StringBuilder sbY = k2.a.Y("RMPagePreviewUploadQueue [", bc.i(this.f18180c), "]: note-", this.f18178a, ", page-");
        sbY.append(this.f18179b);
        return sbY.toString();
    }
}
