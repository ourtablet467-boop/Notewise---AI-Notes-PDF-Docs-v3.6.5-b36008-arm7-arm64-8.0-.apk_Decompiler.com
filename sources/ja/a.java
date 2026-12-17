package ja;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends q9.a implements n {
    public static final Parcelable.Creator<a> CREATOR = new g.i(18);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Status f24929b;

    public a(Status status) {
        this.f24929b = status;
    }

    @Override // com.google.android.gms.common.api.n
    public final Status f() {
        return this.f24929b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f24929b, i11);
        tf.n(iM, parcel);
    }
}
