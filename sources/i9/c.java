package i9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends q9.a {
    public static final Parcelable.Creator<c> CREATOR = new g.i(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23200c;

    public c(boolean z5, String str) {
        if (z5) {
            e0.g(str);
        }
        this.f23199b = z5;
        this.f23200c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f23199b == cVar.f23199b && e0.k(this.f23200c, cVar.f23200c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f23199b), this.f23200c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f23199b ? 1 : 0);
        tf.h(parcel, 2, this.f23200c);
        tf.n(iM, parcel);
    }
}
