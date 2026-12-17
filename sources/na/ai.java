package na;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ai extends q9.a {
    public static final Parcelable.Creator<ai> CREATOR = new bi(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BitmapTeleporter f29998b;

    public ai(BitmapTeleporter bitmapTeleporter) {
        this.f29998b = bitmapTeleporter;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f29998b, i11);
        tf.n(iM, parcel);
    }
}
