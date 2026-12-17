package fk;

import hj.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ek.a {
    private final b _prefs;

    public a(b _prefs) {
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this._prefs = _prefs;
    }

    @Override // ek.a
    public long getLastLocationTime() {
        Long l11 = this._prefs.getLong(com.onesignal.common.threading.b.BASE_THREAD_NAME, "OS_LAST_LOCATION_TIME", -600000L);
        Intrinsics.checkNotNull(l11);
        return l11.longValue();
    }

    @Override // ek.a
    public void setLastLocationTime(long j11) {
        this._prefs.saveLong(com.onesignal.common.threading.b.BASE_THREAD_NAME, "OS_LAST_LOCATION_TIME", Long.valueOf(j11));
    }
}
