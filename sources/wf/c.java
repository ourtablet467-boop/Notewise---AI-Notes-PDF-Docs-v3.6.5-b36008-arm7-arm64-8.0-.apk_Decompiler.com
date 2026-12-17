package wf;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new c1(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f44256c;

    public c(String str) {
        this.f44255b = str;
        this.f44256c = new AtomicLong(0L);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f44255b);
        parcel.writeLong(this.f44256c.get());
    }

    public c(Parcel parcel) {
        this.f44255b = parcel.readString();
        this.f44256c = new AtomicLong(parcel.readLong());
    }
}
