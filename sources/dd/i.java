package dd;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16880g;

    public i(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i11 = w9.d.f44139a;
        e0.i("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f16875b = str;
        this.f16874a = str2;
        this.f16876c = str3;
        this.f16877d = str4;
        this.f16878e = str5;
        this.f16879f = str6;
        this.f16880g = str7;
    }

    public static i a(Context context) {
        o00.k kVar = new o00.k(context, 4);
        String strG = kVar.g("google_app_id");
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return new i(strG, kVar.g("google_api_key"), kVar.g("firebase_database_url"), kVar.g("ga_trackingId"), kVar.g("gcm_defaultSenderId"), kVar.g("google_storage_bucket"), kVar.g("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return e0.k(this.f16875b, iVar.f16875b) && e0.k(this.f16874a, iVar.f16874a) && e0.k(this.f16876c, iVar.f16876c) && e0.k(this.f16877d, iVar.f16877d) && e0.k(this.f16878e, iVar.f16878e) && e0.k(this.f16879f, iVar.f16879f) && e0.k(this.f16880g, iVar.f16880g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16875b, this.f16874a, this.f16876c, this.f16877d, this.f16878e, this.f16879f, this.f16880g});
    }

    public final String toString() {
        oc.d dVar = new oc.d(this);
        dVar.b(this.f16875b, "applicationId");
        dVar.b(this.f16874a, "apiKey");
        dVar.b(this.f16876c, "databaseUrl");
        dVar.b(this.f16878e, "gcmSenderId");
        dVar.b(this.f16879f, "storageBucket");
        dVar.b(this.f16880g, "projectId");
        return dVar.toString();
    }
}
