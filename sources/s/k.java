package s;

import android.hardware.biometrics.BiometricPrompt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static void a(BiometricPrompt.Builder builder, boolean z5) {
        builder.setConfirmationRequired(z5);
    }

    public static void b(BiometricPrompt.Builder builder, boolean z5) {
        builder.setDeviceCredentialAllowed(z5);
    }
}
