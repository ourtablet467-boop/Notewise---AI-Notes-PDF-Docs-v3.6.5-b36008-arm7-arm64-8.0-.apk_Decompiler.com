package n9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import cy.ppZw.ESQJm;
import java.util.Arrays;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends q9.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f29936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f29938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f29933g = new b(0, null, null);
    public static final Parcelable.Creator<b> CREATOR = new g.i(28);

    public b(int i11, int i12, PendingIntent pendingIntent, String str, Integer num) {
        this.f29934b = i11;
        this.f29935c = i12;
        this.f29936d = pendingIntent;
        this.f29937e = str;
        this.f29938f = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f29935c == bVar.f29935c && e0.k(this.f29936d, bVar.f29936d) && e0.k(this.f29937e, bVar.f29937e) && e0.k(this.f29938f, bVar.f29938f);
    }

    public final boolean g() {
        return (this.f29935c == 0 || this.f29936d == null) ? false : true;
    }

    public final boolean h() {
        return this.f29935c == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f29935c), this.f29936d, this.f29937e, this.f29938f});
    }

    public final String toString() {
        oc.d dVar = new oc.d(this);
        dVar.b(l(this.f29935c), HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
        dVar.b(this.f29936d, "resolution");
        dVar.b(this.f29937e, "message");
        dVar.b(this.f29938f, "clientMethodKey");
        return dVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f29934b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f29935c);
        tf.g(parcel, 3, this.f29936d, i11);
        tf.h(parcel, 4, this.f29937e);
        Integer num = this.f29938f;
        if (num != null) {
            tf.l(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        tf.n(iM, parcel);
    }

    public static String l(int i11) {
        if (i11 == 99) {
            return ESQJm.ioEeVzSqF;
        }
        if (i11 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i11) {
            case -1:
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
            case 0:
                return MonitorResult.SUCCESS;
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i11) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i11);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    public b(int i11, PendingIntent pendingIntent, String str) {
        this(1, i11, pendingIntent, str, null);
    }
}
