package h00;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f20985c = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f20987b;

    public d(long j11) {
        AtomicLong atomicLong = new AtomicLong();
        this.f20987b = atomicLong;
        tc.b.f(j11 > 0, "value must be positive");
        this.f20986a = "keepalive time nanos";
        atomicLong.set(j11);
    }
}
