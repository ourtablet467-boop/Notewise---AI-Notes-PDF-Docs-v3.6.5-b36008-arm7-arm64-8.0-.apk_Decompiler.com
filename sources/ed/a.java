package ed;

import android.text.TextUtils;
import c3.lLkm.QMGcFKCmWznq;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import ud.mSe.SRcMOMBVE;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f18049g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", QMGcFKCmWznq.QGrA};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SimpleDateFormat f18050h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Date f18054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18056f;

    public a(String str, String str2, String str3, Date date, long j11, long j12) {
        this.f18051a = str;
        this.f18052b = str2;
        this.f18053c = str3;
        this.f18054d = date;
        this.f18055e = j11;
        this.f18056f = j12;
    }

    public final hd.a a() {
        hd.a aVar = new hd.a();
        aVar.f22197a = SRcMOMBVE.lGyqGkBHOiZrtKx;
        aVar.f22208m = this.f18054d.getTime();
        aVar.f22198b = this.f18051a;
        aVar.f22199c = this.f18052b;
        String str = this.f18053c;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        aVar.f22200d = str;
        aVar.f22201e = this.f18055e;
        aVar.f22206j = this.f18056f;
        return aVar;
    }
}
