package p9;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f34578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34579d;

    public /* synthetic */ u(Intent intent, Object obj, int i11) {
        this.f34577b = i11;
        this.f34578c = intent;
        this.f34579d = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        switch (this.f34577b) {
            case 0:
                Intent intent = this.f34578c;
                if (intent != null) {
                    ((GoogleApiActivity) this.f34579d).startActivityForResult(intent, 2);
                }
                break;
            default:
                Intent intent2 = this.f34578c;
                if (intent2 != null) {
                    ((com.google.android.gms.common.api.internal.h) this.f34579d).startActivityForResult(intent2, 2);
                }
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException unused) {
                Build.FINGERPRINT.contains("generic");
            }
            dialogInterface.dismiss();
        } catch (Throwable th2) {
            dialogInterface.dismiss();
            throw th2;
        }
    }
}
