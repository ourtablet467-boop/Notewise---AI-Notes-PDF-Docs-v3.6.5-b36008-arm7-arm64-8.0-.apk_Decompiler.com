package ba;

import android.os.Parcel;
import android.os.Parcelable;
import ia.v;
import java.util.Arrays;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends q9.a {
    public static final Parcelable.Creator<k> CREATOR = new android.support.v4.media.a(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f2593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f2594c;

    public k(v vVar, v vVar2) {
        this.f2593b = vVar;
        this.f2594c = vVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return e0.k(this.f2593b, kVar.f2593b) && e0.k(this.f2594c, kVar.f2594c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2593b, this.f2594c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        byte[] bArrH = null;
        v vVar = this.f2593b;
        tf.b(parcel, 1, vVar == null ? null : vVar.h());
        v vVar2 = this.f2594c;
        if (vVar2 != null) {
            bArrH = vVar2.h();
        }
        tf.b(parcel, 2, bArrH);
        tf.n(iM, parcel);
    }
}
