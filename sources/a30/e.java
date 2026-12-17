package a30;

import com.huawei.hms.feature.dynamic.ModuleCopy;
import i10.h;
import i10.s;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f83g = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f84a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f85b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f88e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f89f;

    public e(f fVar) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f85b = timeUnit.toNanos(1000L);
        this.f86c = ModuleCopy.f10510b;
        this.f87d = 512;
        this.f88e = timeUnit.toNanos(30000L);
        this.f89f = h.f22892b;
        this.f84a = fVar;
    }

    public final d a() {
        int i11 = this.f87d;
        int i12 = this.f86c;
        if (i11 > i12) {
            f83g.log(Level.WARNING, "maxExportBatchSize should not exceed maxQueueSize. Setting maxExportBatchSize to {0} instead of {1}", new Object[]{Integer.valueOf(i12), Integer.valueOf(this.f87d)});
            this.f87d = this.f86c;
        }
        return new d(this.f84a, this.f89f, this.f85b, this.f86c, this.f87d, this.f88e);
    }
}
