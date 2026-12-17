package ew;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18614b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // h.b, h.a
    public final /* bridge */ /* synthetic */ Intent a(Context context, Object obj) {
        switch (this.f18614b) {
            case 0:
                break;
        }
        return a(context, (String) obj);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // h.b
    /* JADX INFO: renamed from: d */
    public final Intent a(Context context, String str) {
        switch (this.f18614b) {
            case 0:
                String str2 = Environment.DIRECTORY_DOWNLOADS;
                if (!str.endsWith(".m4a")) {
                    str = str.concat(".m4a");
                }
                Intent intentA = super.a(context, str);
                intentA.setType("audio/mp4");
                File externalFilesDir = context.getExternalFilesDir(str2);
                if (externalFilesDir != null) {
                    intentA.putExtra("android.provider.extra.INITIAL_URI", Uri.fromFile(externalFilesDir));
                }
                return intentA;
            default:
                String str3 = Environment.DIRECTORY_DOWNLOADS;
                if (!str.endsWith(".zip")) {
                    str = str.concat(".zip");
                }
                Intent intentA2 = super.a(context, str);
                intentA2.setType("application/zip");
                File externalFilesDir2 = context.getExternalFilesDir(str3);
                if (externalFilesDir2 != null) {
                    intentA2.putExtra("android.provider.extra.INITIAL_URI", Uri.fromFile(externalFilesDir2));
                }
                return intentA2;
        }
    }
}
