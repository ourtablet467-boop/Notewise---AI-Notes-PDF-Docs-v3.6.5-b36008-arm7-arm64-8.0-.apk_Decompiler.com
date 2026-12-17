package eo;

import java.util.Locale;
import oa.bc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final px.d f18192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18193e;

    public j(String str, String str2, long j11, px.d dVar, long j12) {
        this.f18189a = str;
        this.f18190b = str2;
        this.f18191c = j11;
        this.f18192d = dVar;
        this.f18193e = j12;
    }

    public final String toString() {
        Locale.getDefault();
        StringBuilder sbY = k2.a.Y("RMPageSyncQueue [", bc.i(this.f18192d), "] note-", this.f18189a, ", page-");
        sbY.append(this.f18190b);
        return sbY.toString();
    }

    public j(long j11, long j12, String str, String str2) {
        this(str, str2, j11, px.d.QUEUE_ITEM_STATE_PENDING, j12);
    }
}
