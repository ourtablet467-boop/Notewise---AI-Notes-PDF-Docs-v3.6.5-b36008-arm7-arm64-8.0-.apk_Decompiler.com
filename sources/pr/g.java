package pr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import com.huawei.hms.network.base.common.trans.FileBinary;
import cy.g0;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f35577b;

    public g(g0 g0Var) {
        this.f35577b = g0Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // h.b, h.a
    /* JADX INFO: renamed from: d */
    public final Intent a(Context context, String str) {
        String str2;
        String str3;
        Intent intentA;
        File externalFilesDir;
        String str4 = Environment.DIRECTORY_DOWNLOADS;
        g0 g0Var = this.f35577b;
        int iOrdinal = g0Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                str4 = Environment.DIRECTORY_DOWNLOADS;
                str2 = "application/pdf";
                if (!str.endsWith(".pdf")) {
                    str = str.concat(".pdf");
                }
                str3 = str2;
                intentA = super.a(context, str);
                intentA.setType(str3);
                externalFilesDir = context.getExternalFilesDir(str4);
                if (externalFilesDir != null) {
                    intentA.putExtra("android.provider.extra.INITIAL_URI", Uri.fromFile(externalFilesDir));
                }
                return intentA;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    str4 = Environment.DIRECTORY_DOWNLOADS;
                    boolean zEndsWith = str.endsWith(".notewise");
                    str2 = FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM;
                    if (!zEndsWith) {
                        str = str.concat(".notewise");
                    }
                } else if (iOrdinal != 4) {
                    str3 = "*/*";
                }
                intentA = super.a(context, str);
                intentA.setType(str3);
                externalFilesDir = context.getExternalFilesDir(str4);
                if (externalFilesDir != null) {
                    intentA.putExtra("android.provider.extra.INITIAL_URI", Uri.fromFile(externalFilesDir));
                }
                return intentA;
            }
            str3 = str2;
            intentA = super.a(context, str);
            intentA.setType(str3);
            externalFilesDir = context.getExternalFilesDir(str4);
            if (externalFilesDir != null) {
                intentA.putExtra("android.provider.extra.INITIAL_URI", Uri.fromFile(externalFilesDir));
            }
            return intentA;
        }
        throw new IllegalArgumentException("Invalid export format to create document " + g0Var.name());
    }
}
