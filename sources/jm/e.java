package jm;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.support.sms.common.IRf.AWAT;
import im.h;
import im.l;
import java.io.Serializable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import n2.q;
import p40.a0;
import rm.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable, Serializable {
    public static final d CREATOR = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25140b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25144f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f25147i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f25152o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f25154q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f25156s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25157t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25158u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f25159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f25160w;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25141c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25142d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25143e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f25145g = qm.a.f36787c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f25146h = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f25148j = -1;
    public l k = qm.a.f36789e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public im.b f25149l = qm.a.f36788d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public im.g f25150m = qm.a.f36785a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f25151n = Calendar.getInstance().getTimeInMillis();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public im.a f25153p = im.a.REPLACE_EXISTING;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f25155r = true;

    public e() {
        g.CREATOR.getClass();
        this.f25156s = g.f38312c;
        this.f25159v = -1L;
        this.f25160w = -1L;
    }

    public final long a() {
        return this.f25147i;
    }

    public final long b() {
        return this.f25148j;
    }

    public final void c(long j11) {
        this.f25147i = j11;
    }

    public final void d(long j11) {
        this.f25160w = j11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(im.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.f25149l = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(e.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tonyodev.fetch2.database.DownloadInfo");
        e eVar = (e) obj;
        if (this.f25140b == eVar.f25140b && Intrinsics.areEqual(this.f25141c, eVar.f25141c) && Intrinsics.areEqual(this.f25142d, eVar.f25142d) && Intrinsics.areEqual(this.f25143e, eVar.f25143e) && this.f25144f == eVar.f25144f && this.f25145g == eVar.f25145g && Intrinsics.areEqual(this.f25146h, eVar.f25146h) && this.f25147i == eVar.f25147i && this.f25148j == eVar.f25148j && this.k == eVar.k && this.f25149l == eVar.f25149l && this.f25150m == eVar.f25150m && this.f25151n == eVar.f25151n && Intrinsics.areEqual(this.f25152o, eVar.f25152o) && this.f25153p == eVar.f25153p && this.f25154q == eVar.f25154q && this.f25155r == eVar.f25155r && Intrinsics.areEqual(this.f25156s, eVar.f25156s) && this.f25159v == eVar.f25159v && this.f25160w == eVar.f25160w && this.f25157t == eVar.f25157t && this.f25158u == eVar.f25158u) {
            return true;
        }
        return false;
    }

    public final void f(long j11) {
        this.f25159v = j11;
    }

    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f25143e = str;
    }

    public final void h(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f25141c = str;
    }

    public final int hashCode() {
        int iC = df.f.c((this.f25150m.hashCode() + ((this.f25149l.hashCode() + ((this.k.hashCode() + df.f.c(df.f.c((this.f25146h.hashCode() + ((this.f25145g.hashCode() + ((k2.a.T(k2.a.T(k2.a.T(this.f25140b * 31, 31, this.f25141c), 31, this.f25142d), 31, this.f25143e) + this.f25144f) * 31)) * 31)) * 31, 31, this.f25147i), 31, this.f25148j)) * 31)) * 31)) * 31, 31, this.f25151n);
        String str = this.f25152o;
        return Integer.hashCode(this.f25158u) + q.b(this.f25157t, df.f.c(df.f.c((this.f25156s.hashCode() + k2.a.U(df.f.c((this.f25153p.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31)) * 31, 31, this.f25154q), 31, this.f25155r)) * 31, 31, this.f25159v), 31, this.f25160w), 31);
    }

    public final void i(long j11) {
        this.f25148j = j11;
    }

    public final void j(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f25142d = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.f25140b);
        dest.writeString(this.f25141c);
        dest.writeString(this.f25142d);
        dest.writeString(this.f25143e);
        dest.writeInt(this.f25144f);
        dest.writeInt(this.f25145g.f23449b);
        dest.writeSerializable(new HashMap(this.f25146h));
        dest.writeLong(this.f25147i);
        dest.writeLong(this.f25148j);
        dest.writeInt(this.k.f23476b);
        dest.writeInt(this.f25149l.f23423b);
        dest.writeInt(this.f25150m.f23443b);
        dest.writeLong(this.f25151n);
        dest.writeString(this.f25152o);
        dest.writeInt(this.f25153p.f23399b);
        dest.writeLong(this.f25154q);
        dest.writeInt(this.f25155r ? 1 : 0);
        dest.writeLong(this.f25159v);
        dest.writeLong(this.f25160w);
        dest.writeSerializable(new HashMap(a0.n(this.f25156s.f38313b)));
        dest.writeInt(this.f25157t);
        dest.writeInt(this.f25158u);
    }

    public final String toString() {
        int i11 = this.f25140b;
        String str = this.f25141c;
        String str2 = this.f25142d;
        String str3 = this.f25143e;
        int i12 = this.f25144f;
        h hVar = this.f25145g;
        Map map = this.f25146h;
        long j11 = this.f25147i;
        long j12 = this.f25148j;
        l lVar = this.k;
        im.b bVar = this.f25149l;
        im.g gVar = this.f25150m;
        long j13 = this.f25151n;
        String str4 = this.f25152o;
        im.a aVar = this.f25153p;
        long j14 = this.f25154q;
        boolean z5 = this.f25155r;
        g gVar2 = this.f25156s;
        int i13 = this.f25157t;
        int i14 = this.f25158u;
        long j15 = this.f25159v;
        long j16 = this.f25160w;
        StringBuilder sb2 = new StringBuilder("DownloadInfo(id=");
        sb2.append(i11);
        sb2.append(", namespace='");
        sb2.append(str);
        sb2.append("', url='");
        a2.b.q(sb2, str2, "', file='", str3, "', group=");
        sb2.append(i12);
        sb2.append(", priority=");
        sb2.append(hVar);
        sb2.append(", headers=");
        sb2.append(map);
        sb2.append(", downloaded=");
        sb2.append(j11);
        sb2.append(", total=");
        sb2.append(j12);
        sb2.append(", status=");
        sb2.append(lVar);
        sb2.append(", error=");
        sb2.append(bVar);
        sb2.append(", networkType=");
        sb2.append(gVar);
        sb2.append(", created=");
        sb2.append(j13);
        sb2.append(", tag=");
        sb2.append(str4);
        sb2.append(", enqueueAction=");
        sb2.append(aVar);
        sb2.append(", identifier=");
        sb2.append(j14);
        sb2.append(", downloadOnEnqueue=");
        sb2.append(z5);
        sb2.append(", extras=");
        sb2.append(gVar2);
        sb2.append(", autoRetryMaxAttempts=");
        sb2.append(i13);
        sb2.append(", autoRetryAttempts=");
        sb2.append(i14);
        sb2.append(AWAT.qnjpuUv);
        sb2.append(j15);
        sb2.append(", downloadedBytesPerSecond=");
        sb2.append(j16);
        sb2.append(")");
        return sb2.toString();
    }
}
