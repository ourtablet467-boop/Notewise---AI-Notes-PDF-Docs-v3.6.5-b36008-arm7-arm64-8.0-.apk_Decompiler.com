package m60;

import com.huawei.agconnect.config.naP.hQxdeJovh;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.p9;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import l60.z;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f28526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f28530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f28533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28535j;
    public final Long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f28536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Long f28537m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f28538n;

    public j(z canonicalPath, boolean z5, String comment, long j11, long j12, long j13, int i11, long j14, int i12, int i13, Long l11, Long l12, Long l13, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.f28526a = canonicalPath;
        this.f28527b = z5;
        this.f28528c = comment;
        this.f28529d = j11;
        this.f28530e = j12;
        this.f28531f = j13;
        this.f28532g = i11;
        this.f28533h = j14;
        this.f28534i = i12;
        this.f28535j = i13;
        this.k = l11;
        this.f28536l = l12;
        this.f28537m = l13;
        this.f28538n = new ArrayList();
    }

    public /* synthetic */ j(z zVar, boolean z5, String str, long j11, long j12, long j13, int i11, long j14, int i12, int i13, Long l11, Long l12, Long l13, int i14) {
        this(zVar, z5, (i14 & 4) != 0 ? hQxdeJovh.QXTHz : str, (i14 & 8) != 0 ? -1L : j11, (i14 & 16) != 0 ? -1L : j12, (i14 & 32) != 0 ? -1L : j13, (i14 & 64) != 0 ? -1 : i11, (i14 & 128) != 0 ? -1L : j14, (i14 & 256) != 0 ? -1 : i12, (i14 & 512) != 0 ? -1 : i13, (i14 & 1024) != 0 ? null : l11, (i14 & ModuleCopy.f10510b) != 0 ? null : l12, (i14 & p9.b.k) != 0 ? null : l13, null, null, null);
    }
}
