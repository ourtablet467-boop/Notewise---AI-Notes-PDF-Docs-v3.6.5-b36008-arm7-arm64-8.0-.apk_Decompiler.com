package rm;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import n2.q;
import s3.NmQI.dkBqHxjtKjAwuU;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable, Serializable {
    public static final a CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38296b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38297c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f38298d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f38299e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f38300f = -1;

    public final void a(int i11) {
        this.f38297c = i11;
    }

    public final void b(int i11) {
        this.f38296b = i11;
    }

    public final void c(long j11) {
        this.f38300f = j11;
    }

    public final void d(long j11) {
        this.f38299e = j11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(long j11) {
        this.f38298d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tonyodev.fetch2core.DownloadBlockInfo");
        b bVar = (b) obj;
        if (this.f38296b == bVar.f38296b && this.f38297c == bVar.f38297c && this.f38298d == bVar.f38298d && this.f38299e == bVar.f38299e && this.f38300f == bVar.f38300f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f38300f) + df.f.c(df.f.c(((this.f38296b * 31) + this.f38297c) * 31, 31, this.f38298d), 31, this.f38299e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.f38296b);
        dest.writeInt(this.f38297c);
        dest.writeLong(this.f38298d);
        dest.writeLong(this.f38299e);
        dest.writeLong(this.f38300f);
    }

    public final String toString() {
        int i11 = this.f38296b;
        int i12 = this.f38297c;
        long j11 = this.f38298d;
        long j12 = this.f38299e;
        long j13 = this.f38300f;
        StringBuilder sbN = q.n(i11, i12, "DownloadBlock(downloadId=", ", blockPosition=", ", startByte=");
        sbN.append(j11);
        sbN.append(", endByte=");
        sbN.append(j12);
        sbN.append(dkBqHxjtKjAwuU.imvVNFkcYOno);
        return a2.b.j(sbN, j13, ")");
    }
}
