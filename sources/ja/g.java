package ja;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends q9.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationRequest f24933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f24934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f24937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f24938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f24939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f24940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f24941j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f24942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List f24932m = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<g> CREATOR = new g.i(19);

    public g(LocationRequest locationRequest, List list, String str, boolean z5, boolean z11, boolean z12, String str2, boolean z13, boolean z14, String str3, long j11) {
        this.f24933b = locationRequest;
        this.f24934c = list;
        this.f24935d = str;
        this.f24936e = z5;
        this.f24937f = z11;
        this.f24938g = z12;
        this.f24939h = str2;
        this.f24940i = z13;
        this.f24941j = z14;
        this.k = str3;
        this.f24942l = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (e0.k(this.f24933b, gVar.f24933b) && e0.k(this.f24934c, gVar.f24934c) && e0.k(this.f24935d, gVar.f24935d) && this.f24936e == gVar.f24936e && this.f24937f == gVar.f24937f && this.f24938g == gVar.f24938g && e0.k(this.f24939h, gVar.f24939h) && this.f24940i == gVar.f24940i && this.f24941j == gVar.f24941j && e0.k(this.k, gVar.k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f24933b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f24933b);
        String str = this.f24935d;
        if (str != null) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        String str2 = this.f24939h;
        if (str2 != null) {
            sb2.append(" moduleId=");
            sb2.append(str2);
        }
        String str3 = this.k;
        if (str3 != null) {
            sb2.append(" contextAttributionTag=");
            sb2.append(str3);
        }
        sb2.append(" hideAppOps=");
        sb2.append(this.f24936e);
        sb2.append(" clients=");
        sb2.append(this.f24934c);
        sb2.append(" forceCoarseLocation=");
        sb2.append(this.f24937f);
        if (this.f24938g) {
            sb2.append(" exemptFromBackgroundThrottle");
        }
        if (this.f24940i) {
            sb2.append(" locationSettingsIgnored");
        }
        if (this.f24941j) {
            sb2.append(" inaccurateLocationsDelayed");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f24933b, i11);
        tf.k(parcel, 5, this.f24934c);
        tf.h(parcel, 6, this.f24935d);
        tf.l(parcel, 7, 4);
        parcel.writeInt(this.f24936e ? 1 : 0);
        tf.l(parcel, 8, 4);
        parcel.writeInt(this.f24937f ? 1 : 0);
        tf.l(parcel, 9, 4);
        parcel.writeInt(this.f24938g ? 1 : 0);
        tf.h(parcel, 10, this.f24939h);
        tf.l(parcel, 11, 4);
        parcel.writeInt(this.f24940i ? 1 : 0);
        tf.l(parcel, 12, 4);
        parcel.writeInt(this.f24941j ? 1 : 0);
        tf.h(parcel, 13, this.k);
        tf.l(parcel, 14, 8);
        parcel.writeLong(this.f24942l);
        tf.n(iM, parcel);
    }
}
