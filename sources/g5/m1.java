package g5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends c1.b {
    public static final Parcelable.Creator<m1> CREATOR = new bc.b(6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f20113d;

    public m1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            classLoader = androidx.recyclerview.widget.a.class.getClassLoader();
        }
        this.f20113d = parcel.readParcelable(classLoader);
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeParcelable(this.f20113d, 0);
    }
}
