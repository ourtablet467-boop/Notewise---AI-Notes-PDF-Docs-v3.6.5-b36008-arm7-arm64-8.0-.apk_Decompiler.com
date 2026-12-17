package k9;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.m;
import com.huawei.hms.mlsdk.common.internal.client.event.Vv.fTxWeNWwRqg;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l00.a f26167d = new l00.a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f26169c;

    public c(String str) {
        e0.d(str);
        this.f26168b = str;
        this.f26169c = new m(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        l00.a aVar = f26167d;
        Status status = Status.f4650h;
        try {
            String str = this.f26168b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 50);
            sb2.append("https://accounts.google.com/o/oauth2/revoke?token=");
            sb2.append(str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sb2.toString()).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", HttpConstants.ContentTypes.FORM_ENCODING);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f4648f;
            } else {
                aVar.b(fTxWeNWwRqg.LhbD, new Object[0]);
            }
            StringBuilder sb3 = new StringBuilder(String.valueOf(responseCode).length() + 15);
            sb3.append("Response Code: ");
            sb3.append(responseCode);
            aVar.a(sb3.toString(), new Object[0]);
        } catch (IOException e10) {
            aVar.b("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            aVar.b("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.f26169c.f(status);
    }
}
