package ie;

import com.google.android.gms.internal.measurement.u;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23355c;

    public j(int i11) {
        int i12 = i11 + 1;
        int iFloor = (int) Math.floor(Math.log(i12) / Math.log(2.0d));
        this.f23355c = iFloor;
        this.f23354b = (((long) Math.pow(2.0d, iFloor)) - 1) & ((long) i12);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new u(this);
    }
}
