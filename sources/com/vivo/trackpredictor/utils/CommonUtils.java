package com.vivo.trackpredictor.utils;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class CommonUtils {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void copyAssetResource2File(Context context, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th2;
        IOException e10;
        InputStream inputStreamOpen = context.getAssets().open(str);
        File file = new File(str2);
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = inputStreamOpen.read(bArr);
                        if (i11 == -1) {
                            fileOutputStream.flush();
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            file.setReadable(true);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                        th2 = th;
                        inputStreamOpen.close();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        file.setReadable(true);
                        throw th2;
                    }
                } catch (IOException e11) {
                    e10 = e11;
                    e10.getMessage();
                    inputStreamOpen.close();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    file.setReadable(true);
                }
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (IOException e12) {
            fileOutputStream = null;
            e10 = e12;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
        }
    }
}
