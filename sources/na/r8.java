package na;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import c9.tz.ShkgrRFrwilc;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f30510a = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze", "com.waze."};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f30511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f30512c;

    static {
        String str = Build.HARDWARE;
        f30511b = new String[]{"media", (str.equals("goldfish") || str.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : ""};
        f30512c = new String[]{"", "", "com.google.android.apps.docs.storage.legacy"};
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a6 A[Catch: IOException -> 0x0172, FileNotFoundException -> 0x0175, TryCatch #7 {FileNotFoundException -> 0x0175, IOException -> 0x0172, blocks: (B:77:0x0135, B:79:0x014f, B:81:0x0157, B:83:0x0160, B:85:0x0166, B:120:0x01d2, B:122:0x01d6, B:95:0x0187, B:97:0x018d, B:99:0x0193, B:103:0x01a2, B:105:0x01a6, B:107:0x01aa, B:112:0x01bc, B:114:0x01c0, B:116:0x01c4, B:119:0x01cf, B:125:0x01dd, B:126:0x01e2, B:128:0x01e4, B:130:0x01e6, B:131:0x01eb, B:133:0x01ed, B:92:0x0178, B:134:0x01ee, B:136:0x01f4, B:137:0x01f5, B:138:0x01fa, B:139:0x01fb, B:140:0x0204), top: B:167:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01aa A[Catch: IOException -> 0x0172, FileNotFoundException -> 0x0175, TRY_LEAVE, TryCatch #7 {FileNotFoundException -> 0x0175, IOException -> 0x0172, blocks: (B:77:0x0135, B:79:0x014f, B:81:0x0157, B:83:0x0160, B:85:0x0166, B:120:0x01d2, B:122:0x01d6, B:95:0x0187, B:97:0x018d, B:99:0x0193, B:103:0x01a2, B:105:0x01a6, B:107:0x01aa, B:112:0x01bc, B:114:0x01c0, B:116:0x01c4, B:119:0x01cf, B:125:0x01dd, B:126:0x01e2, B:128:0x01e4, B:130:0x01e6, B:131:0x01eb, B:133:0x01ed, B:92:0x0178, B:134:0x01ee, B:136:0x01f4, B:137:0x01f5, B:138:0x01fa, B:139:0x01fb, B:140:0x0204), top: B:167:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01c0 A[Catch: IOException -> 0x0172, FileNotFoundException -> 0x0175, TryCatch #7 {FileNotFoundException -> 0x0175, IOException -> 0x0172, blocks: (B:77:0x0135, B:79:0x014f, B:81:0x0157, B:83:0x0160, B:85:0x0166, B:120:0x01d2, B:122:0x01d6, B:95:0x0187, B:97:0x018d, B:99:0x0193, B:103:0x01a2, B:105:0x01a6, B:107:0x01aa, B:112:0x01bc, B:114:0x01c0, B:116:0x01c4, B:119:0x01cf, B:125:0x01dd, B:126:0x01e2, B:128:0x01e4, B:130:0x01e6, B:131:0x01eb, B:133:0x01ed, B:92:0x0178, B:134:0x01ee, B:136:0x01f4, B:137:0x01f5, B:138:0x01fa, B:139:0x01fb, B:140:0x0204), top: B:167:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c4 A[Catch: IOException -> 0x0172, FileNotFoundException -> 0x0175, TryCatch #7 {FileNotFoundException -> 0x0175, IOException -> 0x0172, blocks: (B:77:0x0135, B:79:0x014f, B:81:0x0157, B:83:0x0160, B:85:0x0166, B:120:0x01d2, B:122:0x01d6, B:95:0x0187, B:97:0x018d, B:99:0x0193, B:103:0x01a2, B:105:0x01a6, B:107:0x01aa, B:112:0x01bc, B:114:0x01c0, B:116:0x01c4, B:119:0x01cf, B:125:0x01dd, B:126:0x01e2, B:128:0x01e4, B:130:0x01e6, B:131:0x01eb, B:133:0x01ed, B:92:0x0178, B:134:0x01ee, B:136:0x01f4, B:137:0x01f5, B:138:0x01fa, B:139:0x01fb, B:140:0x0204), top: B:167:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01d6 A[Catch: IOException -> 0x0172, FileNotFoundException -> 0x0175, TryCatch #7 {FileNotFoundException -> 0x0175, IOException -> 0x0172, blocks: (B:77:0x0135, B:79:0x014f, B:81:0x0157, B:83:0x0160, B:85:0x0166, B:120:0x01d2, B:122:0x01d6, B:95:0x0187, B:97:0x018d, B:99:0x0193, B:103:0x01a2, B:105:0x01a6, B:107:0x01aa, B:112:0x01bc, B:114:0x01c0, B:116:0x01c4, B:119:0x01cf, B:125:0x01dd, B:126:0x01e2, B:128:0x01e4, B:130:0x01e6, B:131:0x01eb, B:133:0x01ed, B:92:0x0178, B:134:0x01ee, B:136:0x01f4, B:137:0x01f5, B:138:0x01fa, B:139:0x01fb, B:140:0x0204), top: B:167:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x01b5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x01cf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0187 A[Catch: IOException -> 0x0172, FileNotFoundException -> 0x0175, TryCatch #7 {FileNotFoundException -> 0x0175, IOException -> 0x0172, blocks: (B:77:0x0135, B:79:0x014f, B:81:0x0157, B:83:0x0160, B:85:0x0166, B:120:0x01d2, B:122:0x01d6, B:95:0x0187, B:97:0x018d, B:99:0x0193, B:103:0x01a2, B:105:0x01a6, B:107:0x01aa, B:112:0x01bc, B:114:0x01c0, B:116:0x01c4, B:119:0x01cf, B:125:0x01dd, B:126:0x01e2, B:128:0x01e4, B:130:0x01e6, B:131:0x01eb, B:133:0x01ed, B:92:0x0178, B:134:0x01ee, B:136:0x01f4, B:137:0x01f5, B:138:0x01fa, B:139:0x01fb, B:140:0x0204), top: B:167:0x0135 }] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r14.f30492a == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        if (r14 != false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.InputStream a(android.content.Context r12, android.net.Uri r13, na.q7 r14) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instruction units count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: na.r8.a(android.content.Context, android.net.Uri, na.q7):java.io.InputStream");
    }

    public static String c(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        return !canonicalPath.endsWith(AgentHeaderCreator.AGENT_DIVIDER) ? canonicalPath.concat(AgentHeaderCreator.AGENT_DIVIDER) : canonicalPath;
    }

    public static void b(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException {
        try {
            StructStat structStatFstat = Os.fstat(parcelFileDescriptor.getFileDescriptor());
            try {
                StructStat structStatLstat = Os.lstat(str);
                boolean zS_ISLNK = OsConstants.S_ISLNK(structStatLstat.st_mode);
                String str2 = ShkgrRFrwilc.zWwYmOybTxz;
                if (!zS_ISLNK) {
                    if (structStatFstat.st_dev == structStatLstat.st_dev && structStatFstat.st_ino == structStatLstat.st_ino) {
                        return;
                    } else {
                        throw new FileNotFoundException(str2.concat(String.valueOf(str)));
                    }
                }
                throw new FileNotFoundException(str2.concat(String.valueOf(str)));
            } catch (ErrnoException e10) {
                throw new IOException(e10);
            }
        } catch (ErrnoException e11) {
            throw new IOException(e11);
        }
    }
}
