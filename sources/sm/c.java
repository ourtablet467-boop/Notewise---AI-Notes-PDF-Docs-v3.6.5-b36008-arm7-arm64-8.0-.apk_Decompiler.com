package sm;

import android.os.Parcel;
import android.os.Parcelable;
import df.f;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import n2.q;
import p40.a0;
import rm.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable, Serializable {
    public static final b CREATOR = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f39343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f39344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f39345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f39346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f39348j;
    public final boolean k;

    public c(int i11, String fileResourceId, long j11, long j12, String authorization, String client, g extras, int i12, int i13, boolean z5) {
        Intrinsics.checkNotNullParameter(fileResourceId, "fileResourceId");
        Intrinsics.checkNotNullParameter(authorization, "authorization");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.f39340b = i11;
        this.f39341c = fileResourceId;
        this.f39342d = j11;
        this.f39343e = j12;
        this.f39344f = authorization;
        this.f39345g = client;
        this.f39346h = extras;
        this.f39347i = i12;
        this.f39348j = i13;
        this.k = z5;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder("{\"Type\":");
        sb2.append(this.f39340b);
        sb2.append(",\"FileResourceId\":");
        sb2.append("\"" + this.f39341c + "\"");
        sb2.append(",\"Range-Start\":");
        sb2.append(this.f39342d);
        sb2.append(",\"Range-End\":");
        sb2.append(this.f39343e);
        sb2.append(",\"Authorization\":");
        sb2.append("\"" + this.f39344f + "\"");
        sb2.append(",\"Client\":");
        sb2.append("\"" + this.f39345g + "\"");
        sb2.append(",\"Extras\":");
        sb2.append(this.f39346h.a());
        sb2.append(",\"Page\":");
        sb2.append(this.f39347i);
        sb2.append(",\"Size\":");
        sb2.append(this.f39348j);
        sb2.append(",\"Persist-Connection\":");
        sb2.append(this.k);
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
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f39340b == cVar.f39340b && Intrinsics.areEqual(this.f39341c, cVar.f39341c) && this.f39342d == cVar.f39342d && this.f39343e == cVar.f39343e && Intrinsics.areEqual(this.f39344f, cVar.f39344f) && Intrinsics.areEqual(this.f39345g, cVar.f39345g) && Intrinsics.areEqual(this.f39346h, cVar.f39346h) && this.f39347i == cVar.f39347i && this.f39348j == cVar.f39348j && this.k == cVar.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + q.b(this.f39348j, q.b(this.f39347i, (this.f39346h.hashCode() + k2.a.T(k2.a.T(f.c(f.c(k2.a.T(Integer.hashCode(this.f39340b) * 31, 31, this.f39341c), 31, this.f39342d), 31, this.f39343e), 31, this.f39344f), 31, this.f39345g)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FileRequest(type=");
        sb2.append(this.f39340b);
        sb2.append(", fileResourceId=");
        sb2.append(this.f39341c);
        sb2.append(", rangeStart=");
        sb2.append(this.f39342d);
        sb2.append(", rangeEnd=");
        sb2.append(this.f39343e);
        sb2.append(", authorization=");
        a2.b.q(sb2, this.f39344f, ", client=", this.f39345g, ", extras=");
        sb2.append(this.f39346h);
        sb2.append(", page=");
        sb2.append(this.f39347i);
        sb2.append(", size=");
        sb2.append(this.f39348j);
        sb2.append(", persistConnection=");
        sb2.append(this.k);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.f39340b);
        dest.writeString(this.f39341c);
        dest.writeLong(this.f39342d);
        dest.writeLong(this.f39343e);
        dest.writeString(this.f39344f);
        dest.writeString(this.f39345g);
        dest.writeSerializable(new HashMap(a0.n(this.f39346h.f38313b)));
        dest.writeInt(this.f39347i);
        dest.writeInt(this.f39348j);
        dest.writeInt(this.k ? 1 : 0);
    }
}
