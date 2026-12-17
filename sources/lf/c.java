package lf;

import android.content.SharedPreferences;
import android.util.Base64;
import com.huawei.hms.support.sms.common.IRf.AWAT;
import dd.h;
import dd.i;
import io.ably.lib.rest.Auth;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f27693c = {Auth.WILDCARD_CLIENTID, AWAT.ZXKLzPUpZxOG, "GCM", ""};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f27694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27695b;

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public c(h hVar) {
        hVar.a();
        this.f27694a = hVar.f16864a.getSharedPreferences("com.google.android.gms.appid", 0);
        hVar.a();
        i iVar = hVar.f16866c;
        String str = iVar.f16878e;
        if (str == null) {
            hVar.a();
            str = iVar.f16875b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 4) {
                    str = null;
                } else {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                }
            }
        }
        this.f27695b = str;
    }

    public final String a() {
        PublicKey publicKeyGeneratePublic;
        synchronized (this.f27694a) {
            String strEncodeToString = null;
            String string = this.f27694a.getString("|S||P|", null);
            if (string == null) {
                return null;
            }
            try {
                publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(string, 8)));
            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
                e10.toString();
                publicKeyGeneratePublic = null;
            }
            if (publicKeyGeneratePublic == null) {
                return null;
            }
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
                strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
            } catch (NoSuchAlgorithmException unused) {
            }
            return strEncodeToString;
        }
    }
}
