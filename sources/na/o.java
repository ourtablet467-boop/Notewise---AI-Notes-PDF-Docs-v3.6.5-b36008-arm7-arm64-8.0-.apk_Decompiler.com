package na;

import android.content.Context;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final void a(Context context) {
        Map mapD;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.checkNotNullExpressionValue(databasePath, "getDatabasePath(...)");
        if (databasePath.exists()) {
            h6.z zVarA = h6.z.a();
            String[] strArr = i6.q.f23123a;
            zVarA.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            Intrinsics.checkNotNullExpressionValue(databasePath2, "getDatabasePath(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "getNoBackupFilesDir(...)");
            String[] strArr2 = i6.q.f23123a;
            int iC = p40.a0.c(strArr2.length);
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
            for (String str : strArr2) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(noBackupFilesDir.getPath() + str));
            }
            o40.h pair = new o40.h(databasePath2, noBackupFilesDir);
            Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
            Intrinsics.checkNotNullParameter(pair, "pair");
            if (linkedHashMap.isEmpty()) {
                mapD = p40.a0.d(pair);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(databasePath2, noBackupFilesDir);
                mapD = linkedHashMap2;
            }
            Iterator it = mapD.entrySet().iterator();
            loop1: while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        break loop1;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    File file = (File) entry.getKey();
                    File file2 = (File) entry.getValue();
                    if (file.exists()) {
                        if (file2.exists()) {
                            h6.z zVarA2 = h6.z.a();
                            String[] strArr3 = i6.q.f23123a;
                            file2.toString();
                            zVarA2.getClass();
                        }
                        if (file.renameTo(file2)) {
                            file.toString();
                            file2.toString();
                        } else {
                            file.toString();
                            file2.toString();
                        }
                        h6.z zVarA3 = h6.z.a();
                        String[] strArr4 = i6.q.f23123a;
                        zVarA3.getClass();
                    }
                }
            }
        }
    }
}
