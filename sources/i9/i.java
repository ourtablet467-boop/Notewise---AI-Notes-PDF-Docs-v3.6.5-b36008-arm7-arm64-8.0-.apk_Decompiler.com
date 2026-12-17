package i9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends q9.a {
    public static final Parcelable.Creator<i> CREATOR = new g.i(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23224c;

    public i(String str, boolean z5) {
        this.f23223b = str;
        this.f23224c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f23223b.equals(iVar.f23223b) && this.f23224c == iVar.f23224c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23223b, Boolean.valueOf(this.f23224c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f23223b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f23224c ? 1 : 0);
        tf.n(iM, parcel);
    }
}
