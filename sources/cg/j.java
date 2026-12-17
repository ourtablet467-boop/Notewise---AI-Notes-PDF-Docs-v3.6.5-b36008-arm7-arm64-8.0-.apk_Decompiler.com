package cg;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new android.support.v4.media.a(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4277c;

    public j() {
        this(e(), a());
    }

    public static long a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    public static long e() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    public final long b() {
        return new j().f4277c - this.f4277c;
    }

    public final long c(j jVar) {
        return jVar.f4277c - this.f4277c;
    }

    public final void d() {
        this.f4276b = e();
        this.f4277c = a();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.f4276b);
        parcel.writeLong(this.f4277c);
    }

    public j(long j11, long j12) {
        this.f4276b = j11;
        this.f4277c = j12;
    }
}
