package rd;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u implements q9.b {
    public static final Parcelable.Creator<u> CREATOR = new b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f38071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f38072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public qd.t f38073d;

    public u(d dVar) {
        this.f38071b = dVar;
        ArrayList arrayList = dVar.f38030f;
        this.f38072c = null;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (!TextUtils.isEmpty(((v) arrayList.get(i11)).f38082j)) {
                this.f38072c = new t(((v) arrayList.get(i11)).f38075c, ((v) arrayList.get(i11)).f38082j, dVar.k);
            }
        }
        if (this.f38072c == null) {
            this.f38072c = new t(dVar.k);
        }
        this.f38073d = dVar.f38035l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f38071b, i11);
        tf.g(parcel, 2, this.f38072c, i11);
        tf.g(parcel, 3, this.f38073d, i11);
        tf.n(iM, parcel);
    }
}
