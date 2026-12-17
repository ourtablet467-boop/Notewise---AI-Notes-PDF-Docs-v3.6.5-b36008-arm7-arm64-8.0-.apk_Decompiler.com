package eo;

import java.util.Locale;
import oa.bc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final px.d f18196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18197d;

    public k(long j11, String str, String str2, px.d dVar) {
        this.f18194a = str;
        this.f18195b = str2;
        this.f18196c = dVar;
        this.f18197d = j11;
    }

    public final String toString() {
        Locale.getDefault();
        StringBuilder sbY = k2.a.Y("RMPageThumbnailUploadQueue [", bc.i(this.f18196c), "]: note-", this.f18195b, ", page-");
        sbY.append(this.f18194a);
        return sbY.toString();
    }

    public k(String str, String str2) {
        this(System.currentTimeMillis(), str, str2, px.d.QUEUE_ITEM_STATE_PENDING);
    }
}
