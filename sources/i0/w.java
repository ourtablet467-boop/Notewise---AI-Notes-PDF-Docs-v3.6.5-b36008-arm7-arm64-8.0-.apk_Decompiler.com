package i0;

import android.app.Notification;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f22732c;

    public w(String str, int i11, Notification notification) {
        this.f22730a = str;
        this.f22731b = i11;
        this.f22732c = notification;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(c.c cVar) {
        String str = this.f22730a;
        int i11 = this.f22731b;
        c.a aVar = (c.a) cVar;
        aVar.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(c.c.f3829g);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i11);
            parcelObtain.writeString(null);
            Notification notification = this.f22732c;
            if (notification != null) {
                parcelObtain.writeInt(1);
                notification.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            aVar.f3827a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
        sb2.append(this.f22730a);
        sb2.append(", id:");
        return a2.b.g(this.f22731b, ", tag:null]", sb2);
    }
}
