package vo;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Size;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import ao.t;
import com.google.common.util.concurrent.c0;
import com.google.common.util.concurrent.j0;
import com.google.common.util.concurrent.y;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.push.constant.RemoteMessageConst;
import cy.h5;
import cy.i5;
import cy.j2;
import cy.k2;
import cy.na;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import uc.f1;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f1 f43498d = f1.u(na.STATIC_FILE_TYPE_IMAGE, na.STATIC_FILE_TYPE_PDF, na.STATIC_FILE_TYPE_AUDIO_RECORDING, na.STATIC_FILE_TYPE_VIDEO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f43499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f43500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pn.h f43501c;

    public i(j0 j0Var, Context context, pn.h hVar) {
        this.f43499a = j0Var;
        this.f43500b = context;
        this.f43501c = hVar;
    }

    public static File E(Context context, na naVar, String str) {
        return new File(new File(context.getFilesDir(), G(naVar)), str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String G(na naVar) {
        int iOrdinal = naVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return "images";
            }
            if (iOrdinal == 2) {
                return ao.n.COLLECTION_NAME;
            }
            if (iOrdinal == 3) {
                return ao.a.COLLECTION_NAME;
            }
            if (iOrdinal == 4) {
                return t.COLLECTION_NAME;
            }
            if (iOrdinal != 5) {
                throw new IncompatibleClassChangeError();
            }
        }
        return "unknown";
    }

    public static byte[] N(ZipInputStream zipInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i11 = zipInputStream.read(bArr, 0, 1024);
            if (i11 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String d(InputStream inputStream, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 <= 0) {
                    String name = file.getName();
                    fileOutputStream.close();
                    return name;
                }
                fileOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void e(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            d(fileInputStream, file2);
            fileInputStream.close();
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static boolean m(File file) {
        if (file == null || !file.isDirectory()) {
            if (file == null || !file.isFile()) {
                return false;
            }
            return file.delete();
        }
        String[] list = file.list();
        if (list != null) {
            for (String str : list) {
                if (!m(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static void n(String str) {
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static long u(File file) {
        long jU = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jU = (file2.isDirectory() ? u(file2) : file2.length()) + jU;
            }
        }
        return jU;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int A(Uri uri) {
        int iC = 1;
        try {
            InputStream inputStreamOpenInputStream = this.f43500b.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    iC = new q1.g(inputStreamOpenInputStream).c();
                } catch (Throwable th2) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
        } catch (IOException unused) {
        }
        return iC;
    }

    public final Size B(Uri uri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.f43500b.getContentResolver(), uri);
            int iA = A(uri);
            if (bitmap == null) {
                return null;
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width < 1 || height < 1) {
                return null;
            }
            return (iA == 6 || iA == 8 || iA == 5 || iA == 7) ? new Size(height, width) : new Size(width, height);
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final i5 C(String str) {
        Integer num;
        pn.h hVar = this.f43501c;
        synchronized (hVar) {
            try {
                num = (Integer) hVar.b(str, 3, new mz.b(12, new nx.d(13)));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (num != null) {
            int[] iArr = {-1};
            int[] iArr2 = {-1};
            boolean[] zArr = {true};
            boolean[] zArr2 = {false};
            if (hVar.c(str, new df.e(11, iArr, iArr2, zArr2, zArr)) && zArr2[0] && iArr[0] > 0 && iArr2[0] > 0) {
                h5 h5VarR = i5.r();
                h5VarR.m(num.intValue());
                h5VarR.o(iArr[0]);
                h5VarR.j(iArr2[0]);
                h5VarR.l(zArr[0]);
                h5VarR.n(H(na.STATIC_FILE_TYPE_PDF, str));
                return (i5) h5VarR.m19build();
            }
        }
        return null;
    }

    public final String D() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43500b.getCacheDir().getAbsolutePath());
        String strK = a2.b.k(sb2, File.separator, "pdfPageCacheImage");
        File file = new File(strK);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strK;
    }

    public final String F(na naVar, String str) {
        return this.f43500b.getFilesDir().getAbsolutePath() + I(naVar, str).getPath();
    }

    public final long H(na naVar, String str) {
        File fileE = E(this.f43500b, naVar, str);
        if (!fileE.exists()) {
            return 0L;
        }
        try {
            return new File(fileE.getPath()).length();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public final Uri I(na naVar, String str) {
        Context context = this.f43500b;
        return FileProvider.d(context, E(context, naVar, str));
    }

    public final String J() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43500b.getCacheDir().getAbsolutePath());
        String strK = a2.b.k(sb2, File.separator, "misc");
        File file = new File(strK);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strK;
    }

    public final String K(na naVar) {
        return new File(this.f43500b.getCacheDir(), G(naVar)).getAbsolutePath();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #2 {all -> 0x0055, blocks: (B:18:0x003c, B:19:0x0042), top: B:42:0x000b }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final long L(Uri uri) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(this.f43500b, uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                if (strExtractMetadata == null) {
                    if (Build.VERSION.SDK_INT < 29) {
                        mediaMetadataRetriever.release();
                    }
                    return 0L;
                }
                long j11 = Long.parseLong(strExtractMetadata);
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        s.f.t(mediaMetadataRetriever);
                        return j11;
                    }
                    mediaMetadataRetriever.release();
                    return j11;
                } catch (Throwable unused) {
                }
            } catch (Throwable th2) {
                try {
                    xm.c.l("Failed to get video duration", th2);
                    if (Build.VERSION.SDK_INT < 29) {
                        mediaMetadataRetriever.release();
                    }
                } catch (Throwable th3) {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            s.f.t(mediaMetadataRetriever);
                        } else {
                            mediaMetadataRetriever.release();
                        }
                    } catch (Throwable unused2) {
                    }
                    throw th3;
                }
            }
            s.f.t(mediaMetadataRetriever);
        } catch (Throwable unused3) {
        }
        return 0L;
    }

    public final Bitmap M(Uri uri) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(this.f43500b, uri);
            long jMax = Math.max(0L, 0L);
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(1000 * jMax, 2);
            if (frameAtTime == null && jMax != 0) {
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    s.f.t(mediaMetadataRetriever);
                    return frameAtTime;
                }
                mediaMetadataRetriever.release();
                return frameAtTime;
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    s.f.t(mediaMetadataRetriever);
                } else {
                    mediaMetadataRetriever.release();
                }
            } catch (Throwable unused3) {
            }
            return null;
        }
    }

    public final boolean a(na naVar, String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                return E(this.f43500b, naVar, str).exists();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public final boolean b(na naVar, String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                return new File(K(naVar), str).exists();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String c(Uri uri, File file) throws IOException {
        InputStream inputStreamOpenInputStream = this.f43500b.getContentResolver().openInputStream(uri);
        try {
            String strD = d(inputStreamOpenInputStream, file);
            inputStreamOpenInputStream.close();
            return strD;
        } catch (Throwable th2) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    public final void f(na naVar, String str, ZipInputStream zipInputStream) throws IOException {
        File fileJ = j(naVar, str);
        d(zipInputStream, fileJ);
        if (naVar.equals(na.STATIC_FILE_TYPE_IMAGE)) {
            r(fileJ);
        }
    }

    public final y g(Uri uri) {
        g gVar = new g(this, na.STATIC_FILE_TYPE_PDF, 1);
        j0 j0Var = this.f43499a;
        return c0.k(y.C(j0Var.i((Callable) gVar)), new uy.j(1, this, uri), j0Var);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void h(ZipOutputStream zipOutputStream, na naVar, String str) throws IOException {
        InputStream inputStreamOpenInputStream = this.f43500b.getContentResolver().openInputStream(I(naVar, str));
        try {
            byte[] bArr = new byte[p9.b.k];
            while (true) {
                int i11 = inputStreamOpenInputStream.read(bArr);
                if (i11 <= 0) {
                    inputStreamOpenInputStream.close();
                    return;
                }
                zipOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    public final File i() {
        File file = new File(J() + File.separator + iy.a.b());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File j(na naVar, String str) {
        File file = new File(new File(this.f43500b.getFilesDir(), G(naVar)).getAbsolutePath());
        if (!file.exists()) {
            file.mkdirs();
        }
        if (str == null) {
            str = iy.a.b();
        }
        return new File(file, str);
    }

    public final File k(String str) {
        String strJ = J();
        if (str == null) {
            str = iy.a.b();
        }
        return new File(strJ, str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final File l(na naVar) throws IOException {
        File file = new File(K(naVar));
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            File fileCreateTempFile = File.createTempFile(G(naVar), null, file);
            fileCreateTempFile.deleteOnExit();
            return fileCreateTempFile;
        } catch (IOException e10) {
            Objects.toString(naVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void o(na naVar, String str) {
        if (str != null) {
            if (naVar.equals(na.STATIC_FILE_TYPE_PDF)) {
                pn.h hVar = this.f43501c;
                synchronized (hVar) {
                    try {
                        int length = str.length();
                        int iCharCount = 0;
                        while (true) {
                            if (iCharCount >= length) {
                                break;
                            }
                            int iCodePointAt = str.codePointAt(iCharCount);
                            if (!Character.isWhitespace(iCodePointAt)) {
                                hVar.f35479b.remove(str);
                                hVar.f35480c.remove(str);
                                hVar.f35481d.remove(str);
                                break;
                            }
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            File fileE = E(this.f43500b, naVar, str);
            if (fileE.exists() && fileE.delete()) {
                Objects.toString(naVar);
            }
        }
    }

    public final void p(na naVar, h2 h2Var) {
        Iterator it = h2Var.iterator();
        while (it.hasNext()) {
            o(naVar, (String) it.next());
        }
    }

    public final void q(na naVar, String str, String str2) {
        if (a(naVar, str)) {
            File fileJ = j(naVar, str2);
            try {
                Objects.toString(naVar);
                e(E(this.f43500b, naVar, str), fileJ);
            } catch (Throwable unused) {
            }
        }
    }

    public final void r(File file) {
        Context context = this.f43500b;
        Uri uriD = FileProvider.d(context, file);
        int iA = A(uriD);
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uriD);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), oz.c.b(bitmap.getWidth(), bitmap.getHeight(), iA), true);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.WEBP, 90, fileOutputStream);
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final long s(String str) {
        Context context = this.f43500b;
        na naVar = na.STATIC_FILE_TYPE_AUDIO_RECORDING;
        File fileE = E(context, naVar, str);
        long j11 = 0;
        if (!fileE.exists()) {
            return 0L;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(context, I(naVar, str));
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata != null) {
                j11 = Long.parseLong(strExtractMetadata);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                s.f.t(mediaMetadataRetriever);
            }
        } catch (Throwable th2) {
            xm.c.l("Failed to get audio recording duration with MediaMetadataRetriever", th2);
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    s.f.t(mediaMetadataRetriever);
                } catch (Exception unused) {
                }
            }
        }
        if (j11 < 1000) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                try {
                    mediaExtractor.setDataSource(fileE.getPath());
                    int trackCount = mediaExtractor.getTrackCount();
                    if (trackCount > 0) {
                        for (int i11 = 0; i11 < trackCount; i11++) {
                            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i11);
                            String string = trackFormat.getString("mime");
                            if (string != null && string.startsWith("audio/") && trackFormat.containsKey("durationUs")) {
                                long j12 = trackFormat.getLong("durationUs") / 1000;
                                if (j12 > j11) {
                                    j11 = j12;
                                }
                            }
                        }
                    }
                } catch (IOException e10) {
                    xm.c.l("Failed to extract audio duration with MediaExtractor", e10);
                }
                mediaExtractor.release();
            } catch (Throwable th3) {
                mediaExtractor.release();
                throw th3;
            }
        }
        return j11;
    }

    public final String t() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43500b.getCacheDir().getAbsolutePath());
        String strK = a2.b.k(sb2, File.separator, "cacheImage");
        File file = new File(strK);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strK;
    }

    public final String v(Uri uri) {
        int iLastIndexOf;
        String extensionFromMimeType;
        String strW = w(uri);
        if (strW != null && (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(strW)) != null) {
            return extensionFromMimeType;
        }
        String path = uri.getPath();
        if (path == null || (iLastIndexOf = path.lastIndexOf(46)) == -1) {
            return null;
        }
        return path.substring(iLastIndexOf + 1);
    }

    public final String w(Uri uri) {
        if (RemoteMessageConst.Notification.CONTENT.equals(uri.getScheme())) {
            return this.f43500b.getContentResolver().getType(uri);
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase());
    }

    public final String x(Uri uri) {
        Uri uri2;
        String string;
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = this.f43500b.getContentResolver().query(uri2, null, null, null, null);
                try {
                    cursorQuery.getClass();
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    cursorQuery.moveToFirst();
                    string = cursorQuery.getString(columnIndex);
                    cursorQuery.close();
                } catch (Throwable th2) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            } catch (Throwable unused) {
                string = null;
            }
        } catch (Throwable unused2) {
            uri2 = uri;
        }
        if (string == null && uri2.getLastPathSegment() != null) {
            String[] strArrSplit = uri2.getLastPathSegment().split("\\.");
            if (strArrSplit.length > 0) {
                string = strArrSplit[0];
            }
        }
        if (string == null) {
            string = "";
        }
        return string;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final long y(Uri uri) {
        Uri uri2;
        int columnIndex;
        Context context = this.f43500b;
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_size")) != -1 && !cursorQuery.isNull(columnIndex)) {
                            long j11 = cursorQuery.getLong(columnIndex);
                            if (j11 > 0) {
                                cursorQuery.close();
                                return j11;
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            cursorQuery.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            uri2 = uri;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri2, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                try {
                    if (assetFileDescriptorOpenAssetFileDescriptor.getLength() > 0) {
                        long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                        return length;
                    }
                } catch (Throwable th4) {
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
            }
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                assetFileDescriptorOpenAssetFileDescriptor.close();
            }
        } catch (Throwable unused3) {
        }
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri2);
            if (inputStreamOpenInputStream == null) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return 0L;
            }
            try {
                byte[] bArr = new byte[8192];
                long j12 = 0;
                while (true) {
                    int i11 = inputStreamOpenInputStream.read(bArr);
                    if (i11 == -1) {
                        inputStreamOpenInputStream.close();
                        return j12;
                    }
                    j12 += (long) i11;
                }
            } catch (Throwable th6) {
                try {
                    inputStreamOpenInputStream.close();
                    throw th6;
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                    throw th6;
                }
            }
        } catch (Throwable unused4) {
            return 0L;
        }
    }

    public final k2 z(Uri uri) {
        long jY = y(uri);
        Size sizeB = B(uri);
        if (sizeB == null) {
            try {
                InputStream inputStreamOpenInputStream = this.f43500b.getContentResolver().openInputStream(uri);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    Size size = new Size(options.outWidth, options.outHeight);
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    sizeB = size;
                } catch (Throwable th2) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            } catch (Throwable unused) {
                sizeB = new Size(0, 0);
            }
        }
        j2 j2VarP = k2.p();
        j2VarP.j(jY);
        j2VarP.m(sizeB.getWidth());
        j2VarP.l(sizeB.getHeight());
        return (k2) j2VarP.m19build();
    }
}
