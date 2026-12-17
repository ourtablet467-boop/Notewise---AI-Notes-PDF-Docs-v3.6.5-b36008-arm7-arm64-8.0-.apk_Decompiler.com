package s;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import androidx.lifecycle.i0;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import lo.h0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends BiometricPrompt$AuthenticationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f38445a;

    public a(d dVar) {
        this.f38445a = dVar;
    }

    public void onAuthenticationError(int i11, CharSequence charSequence) {
        this.f38445a.a(i11, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((t) this.f38445a).f38461a;
        if (weakReference.get() != null && ((v) weakReference.get()).k) {
            v vVar = (v) weakReference.get();
            if (vVar.f38479r == null) {
                vVar.f38479r = new i0();
            }
            v.M(vVar.f38479r, Boolean.TRUE);
        }
    }

    public void onAuthenticationHelp(int i11, CharSequence charSequence) {
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential identityCredentialB;
        h0 h0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher cipherD = y.d(cryptoObject);
            if (cipherD != null) {
                h0Var = new h0(cipherD);
            } else {
                Signature signatureF = y.f(cryptoObject);
                if (signatureF != null) {
                    h0Var = new h0(signatureF);
                } else {
                    Mac macE = y.e(cryptoObject);
                    if (macE != null) {
                        h0Var = new h0(macE);
                    } else if (Build.VERSION.SDK_INT >= 30 && (identityCredentialB = z.b(cryptoObject)) != null) {
                        h0Var = new h0(identityCredentialB);
                    }
                }
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        int iA = -1;
        if (i11 >= 30) {
            if (authenticationResult != null) {
                iA = c.a(authenticationResult);
            }
        } else if (i11 != 29) {
            iA = 2;
        }
        this.f38445a.b(new q(h0Var, iA));
    }
}
