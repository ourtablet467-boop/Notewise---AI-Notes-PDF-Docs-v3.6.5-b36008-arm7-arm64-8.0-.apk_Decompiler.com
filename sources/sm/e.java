package sm;

import android.os.Parcel;
import android.os.Parcelable;
import df.f;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable, Serializable {
    public static final d CREATOR = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f39352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f39353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f39354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f39355h;

    public e(int i11, int i12, int i13, long j11, long j12, String md5, String sessionId) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f39349b = i11;
        this.f39350c = i12;
        this.f39351d = i13;
        this.f39352e = j11;
        this.f39353f = j12;
        this.f39354g = md5;
        this.f39355h = sessionId;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder("{\"Status\":");
        sb2.append(this.f39349b);
        sb2.append(",\"Md5\":");
        sb2.append("\"" + this.f39354g + "\"");
        sb2.append(",\"Connection\":");
        sb2.append(this.f39351d);
        sb2.append(",\"Date\":");
        sb2.append(this.f39352e);
        sb2.append(",\"Content-Length\":");
        sb2.append(this.f39353f);
        sb2.append(",\"Type\":");
        sb2.append(this.f39350c);
        sb2.append(",\"SessionId\":");
        sb2.append(this.f39355h);
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f39349b == eVar.f39349b && this.f39350c == eVar.f39350c && this.f39351d == eVar.f39351d && this.f39352e == eVar.f39352e && this.f39353f == eVar.f39353f && Intrinsics.areEqual(this.f39354g, eVar.f39354g) && Intrinsics.areEqual(this.f39355h, eVar.f39355h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f39355h.hashCode() + k2.a.T(f.c(f.c(q.b(this.f39351d, q.b(this.f39350c, Integer.hashCode(this.f39349b) * 31, 31), 31), 31, this.f39352e), 31, this.f39353f), 31, this.f39354g);
    }

    public final String toString() {
        StringBuilder sbN = q.n(this.f39349b, this.f39350c, "FileResponse(status=", ", type=", ", connection=");
        sbN.append(this.f39351d);
        sbN.append(", date=");
        sbN.append(this.f39352e);
        sbN.append(", contentLength=");
        sbN.append(this.f39353f);
        sbN.append(", md5=");
        return s.f.q(sbN, this.f39354g, ", sessionId=", this.f39355h, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.f39349b);
        dest.writeInt(this.f39350c);
        dest.writeInt(this.f39351d);
        dest.writeLong(this.f39352e);
        dest.writeLong(this.f39353f);
        dest.writeString(this.f39354g);
        dest.writeString(this.f39355h);
    }
}
