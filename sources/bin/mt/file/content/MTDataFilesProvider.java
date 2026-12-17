package bin.mt.file.content;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsProvider;
import android.system.ErrnoException;
import android.system.Os;
import android.system.StructStat;
import android.webkit.MimeTypeMap;
import com.huawei.hms.network.base.common.trans.FileBinary;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MTDataFilesProvider extends DocumentsProvider {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f3253g = {"root_id", "mime_types", "flags", RemoteMessageConst.Notification.ICON, "title", "summary", "document_id"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f3254h = {"document_id", "mime_type", "_display_name", "last_modified", "flags", "_size", "mt_extras"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f3256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f3257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f3258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f3259f;

    public static boolean a(File file) {
        boolean z5;
        File[] fileArrListFiles;
        if (file.isDirectory()) {
            try {
                z5 = (Os.lstat(file.getPath()).st_mode & 61440) == 40960;
            } catch (ErrnoException e10) {
                e10.printStackTrace();
            }
            if (!z5 && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (!a(file2)) {
                        return false;
                    }
                }
            }
        }
        return file.delete();
    }

    public static String c(File file) {
        if (file.isDirectory()) {
            return "vnd.android.document/directory";
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM;
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(iLastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM;
    }

    @Override // android.provider.DocumentsProvider, android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        this.f3255b = context.getPackageName();
        File parentFile = context.getFilesDir().getParentFile();
        this.f3256c = parentFile;
        String path = parentFile.getPath();
        if (path.startsWith("/data/user/")) {
            this.f3257d = new File("/data/user_de/" + path.substring(11));
        }
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            this.f3258e = externalFilesDir.getParentFile();
        }
        this.f3259f = context.getObbDir();
    }

    public final File b(String str, boolean z5) throws FileNotFoundException {
        String strSubstring;
        if (!str.startsWith(this.f3255b)) {
            throw new FileNotFoundException(str.concat(" not found"));
        }
        String strSubstring2 = str.substring(this.f3255b.length());
        if (strSubstring2.startsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
            strSubstring2 = strSubstring2.substring(1);
        }
        File file = null;
        if (strSubstring2.isEmpty()) {
            return null;
        }
        int iIndexOf = strSubstring2.indexOf(47);
        if (iIndexOf == -1) {
            strSubstring = "";
        } else {
            String strSubstring3 = strSubstring2.substring(0, iIndexOf);
            strSubstring = strSubstring2.substring(iIndexOf + 1);
            strSubstring2 = strSubstring3;
        }
        if (strSubstring2.equalsIgnoreCase(RemoteMessageConst.DATA)) {
            file = new File(this.f3256c, strSubstring);
        } else if (strSubstring2.equalsIgnoreCase("android_data") && this.f3258e != null) {
            file = new File(this.f3258e, strSubstring);
        } else if (strSubstring2.equalsIgnoreCase("android_obb") && this.f3259f != null) {
            file = new File(this.f3259f, strSubstring);
        } else if (strSubstring2.equalsIgnoreCase("user_de_data") && this.f3257d != null) {
            file = new File(this.f3257d, strSubstring);
        }
        if (file == null) {
            throw new FileNotFoundException(str.concat(" not found"));
        }
        if (z5) {
            try {
                Os.lstat(file.getPath());
            } catch (Exception unused) {
                throw new FileNotFoundException(str.concat(" not found"));
            }
        }
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    @Override // android.provider.DocumentsProvider, android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        byte b11;
        String message;
        Bundle bundleCall = super.call(str, str2, bundle);
        if (bundleCall != null) {
            return bundleCall;
        }
        if (!str.startsWith("mt:")) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        try {
            List<String> pathSegments = ((Uri) bundle.getParcelable("uri")).getPathSegments();
            String str3 = pathSegments.size() >= 4 ? pathSegments.get(3) : pathSegments.get(1);
            int iHashCode = str.hashCode();
            if (iHashCode != -1645162251) {
                if (iHashCode != 214442514) {
                    if (iHashCode == 1713485102 && str.equals("mt:setLastModified")) {
                        b11 = 0;
                    } else {
                        b11 = -1;
                    }
                } else if (str.equals("mt:createSymlink")) {
                    b11 = 2;
                } else {
                    b11 = -1;
                }
            } else if (str.equals("mt:setPermissions")) {
                b11 = 1;
            } else {
                b11 = -1;
            }
            if (b11 == 0) {
                File fileB = b(str3, true);
                if (fileB == null) {
                    bundle2.putBoolean("result", false);
                } else {
                    bundle2.putBoolean("result", fileB.setLastModified(bundle.getLong("time")));
                }
            } else if (b11 != 1) {
                if (b11 != 2) {
                    bundle2.putBoolean("result", false);
                    message = "Unsupported method: ".concat(str);
                } else {
                    File fileB2 = b(str3, false);
                    if (fileB2 == null) {
                        bundle2.putBoolean("result", false);
                    } else {
                        try {
                            Os.symlink(bundle.getString("path"), fileB2.getPath());
                            bundle2.putBoolean("result", true);
                        } catch (ErrnoException e10) {
                            bundle2.putBoolean("result", false);
                            message = e10.getMessage();
                            bundle2.putString("message", message);
                        }
                    }
                }
                bundle2.putString("message", message);
            } else {
                File fileB3 = b(str3, true);
                if (fileB3 == null) {
                    bundle2.putBoolean("result", false);
                } else {
                    try {
                        Os.chmod(fileB3.getPath(), bundle.getInt("permissions"));
                        bundle2.putBoolean("result", true);
                    } catch (ErrnoException e11) {
                        bundle2.putBoolean("result", false);
                        message = e11.getMessage();
                        bundle2.putString("message", message);
                    }
                }
            }
        } catch (Exception e12) {
            bundle2.putBoolean("result", false);
            bundle2.putString("message", e12.toString());
        }
        return bundle2;
    }

    @Override // android.provider.DocumentsProvider
    public final String createDocument(String str, String str2, String str3) throws FileNotFoundException {
        StringBuilder sb2;
        File fileB = b(str, true);
        if (fileB != null) {
            File file = new File(fileB, str3);
            int i11 = 2;
            while (file.exists()) {
                file = new File(fileB, str3 + " (" + i11 + ")");
                i11++;
            }
            try {
                if ("vnd.android.document/directory".equals(str2) ? file.mkdir() : file.createNewFile()) {
                    if (str.endsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
                        sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(file.getName());
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(AgentHeaderCreator.AGENT_DIVIDER);
                        sb2.append(file.getName());
                    }
                    str = sb2.toString();
                    return str;
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        throw new FileNotFoundException("Failed to create document in " + str + " with name " + str3);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    public final void d(MatrixCursor matrixCursor, String str, File file) throws FileNotFoundException {
        int i11;
        String name;
        if (file == null) {
            file = b(str, true);
        }
        boolean z5 = false;
        if (file == null) {
            MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
            rowBuilderNewRow.add("document_id", this.f3255b);
            rowBuilderNewRow.add("_display_name", this.f3255b);
            rowBuilderNewRow.add("_size", 0L);
            rowBuilderNewRow.add("mime_type", "vnd.android.document/directory");
            rowBuilderNewRow.add("last_modified", 0);
            rowBuilderNewRow.add("flags", 0);
            return;
        }
        if (file.isDirectory()) {
            if (file.canWrite()) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        } else if (file.canWrite()) {
            i11 = 2;
        } else {
            i11 = 0;
        }
        if (file.getParentFile().canWrite()) {
            i11 = i11 | 4 | 64;
        }
        String path = file.getPath();
        if (path.equals(this.f3256c.getPath())) {
            name = RemoteMessageConst.DATA;
        } else {
            File file2 = this.f3258e;
            if (file2 == null || !path.equals(file2.getPath())) {
                File file3 = this.f3259f;
                if (file3 == null || !path.equals(file3.getPath())) {
                    File file4 = this.f3257d;
                    if (file4 == null || !path.equals(file4.getPath())) {
                        name = file.getName();
                        z5 = true;
                    } else {
                        name = "user_de_data";
                    }
                } else {
                    name = "android_obb";
                }
            } else {
                name = "android_data";
            }
        }
        MatrixCursor.RowBuilder rowBuilderNewRow2 = matrixCursor.newRow();
        rowBuilderNewRow2.add("document_id", str);
        rowBuilderNewRow2.add("_display_name", name);
        rowBuilderNewRow2.add("_size", Long.valueOf(file.length()));
        rowBuilderNewRow2.add("mime_type", c(file));
        rowBuilderNewRow2.add("last_modified", Long.valueOf(file.lastModified()));
        rowBuilderNewRow2.add("flags", Integer.valueOf(i11));
        rowBuilderNewRow2.add("mt_path", file.getAbsolutePath());
        if (z5) {
            try {
                StringBuilder sb2 = new StringBuilder();
                StructStat structStatLstat = Os.lstat(path);
                sb2.append(structStatLstat.st_mode);
                sb2.append("|");
                sb2.append(structStatLstat.st_uid);
                sb2.append("|");
                sb2.append(structStatLstat.st_gid);
                if ((structStatLstat.st_mode & 61440) == 40960) {
                    sb2.append("|");
                    sb2.append(Os.readlink(path));
                }
                rowBuilderNewRow2.add("mt_extras", sb2.toString());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // android.provider.DocumentsProvider
    public final void deleteDocument(String str) throws FileNotFoundException {
        File fileB = b(str, true);
        if (fileB == null || !a(fileB)) {
            throw new FileNotFoundException("Failed to delete document ".concat(str));
        }
    }

    @Override // android.provider.DocumentsProvider
    public final String getDocumentType(String str) throws FileNotFoundException {
        File fileB = b(str, true);
        return fileB == null ? "vnd.android.document/directory" : c(fileB);
    }

    @Override // android.provider.DocumentsProvider
    public final boolean isChildDocument(String str, String str2) {
        return str2.startsWith(str);
    }

    @Override // android.provider.DocumentsProvider
    public final String moveDocument(String str, String str2, String str3) throws FileNotFoundException {
        File fileB = b(str, true);
        File fileB2 = b(str3, true);
        if (fileB != null && fileB2 != null) {
            File file = new File(fileB2, fileB.getName());
            if (!file.exists() && fileB.renameTo(file)) {
                if (str3.endsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
                    return str3 + file.getName();
                }
                return str3 + AgentHeaderCreator.AGENT_DIVIDER + file.getName();
            }
        }
        throw new FileNotFoundException("Filed to move document " + str + " to " + str3);
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.provider.DocumentsProvider
    public final ParcelFileDescriptor openDocument(String str, String str2, CancellationSignal cancellationSignal) throws FileNotFoundException {
        File fileB = b(str, false);
        if (fileB != null) {
            return ParcelFileDescriptor.open(fileB, ParcelFileDescriptor.parseMode(str2));
        }
        throw new FileNotFoundException(str.concat(" not found"));
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryChildDocuments(String str, String[] strArr, String str2) throws FileNotFoundException {
        if (str.endsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
            str = str.substring(0, str.length() - 1);
        }
        if (strArr == null) {
            strArr = f3254h;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        File fileB = b(str, true);
        if (fileB == null) {
            d(matrixCursor, str.concat("/data"), this.f3256c);
            File file = this.f3258e;
            if (file != null && file.exists()) {
                d(matrixCursor, str.concat("/android_data"), this.f3258e);
            }
            File file2 = this.f3259f;
            if (file2 != null && file2.exists()) {
                d(matrixCursor, str.concat("/android_obb"), this.f3259f);
            }
            File file3 = this.f3257d;
            if (file3 != null && file3.exists()) {
                d(matrixCursor, str.concat("/user_de_data"), this.f3257d);
            }
        } else {
            File[] fileArrListFiles = fileB.listFiles();
            if (fileArrListFiles != null) {
                for (File file4 : fileArrListFiles) {
                    d(matrixCursor, str + AgentHeaderCreator.AGENT_DIVIDER + file4.getName(), file4);
                }
            }
        }
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryDocument(String str, String[] strArr) throws FileNotFoundException {
        if (strArr == null) {
            strArr = f3254h;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        d(matrixCursor, str, null);
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryRoots(String[] strArr) {
        ApplicationInfo applicationInfo = getContext().getApplicationInfo();
        String string = applicationInfo.loadLabel(getContext().getPackageManager()).toString();
        if (strArr == null) {
            strArr = f3253g;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add("root_id", this.f3255b);
        rowBuilderNewRow.add("document_id", this.f3255b);
        rowBuilderNewRow.add("summary", this.f3255b);
        rowBuilderNewRow.add("flags", 17);
        rowBuilderNewRow.add("title", string);
        rowBuilderNewRow.add("mime_types", "*/*");
        rowBuilderNewRow.add(RemoteMessageConst.Notification.ICON, Integer.valueOf(applicationInfo.icon));
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final void removeDocument(String str, String str2) throws FileNotFoundException {
        deleteDocument(str);
    }

    @Override // android.provider.DocumentsProvider
    public final String renameDocument(String str, String str2) throws FileNotFoundException {
        File fileB = b(str, true);
        if (fileB == null || !fileB.renameTo(new File(fileB.getParentFile(), str2))) {
            throw new FileNotFoundException("Failed to rename document " + str + " to " + str2);
        }
        return str.substring(0, str.lastIndexOf(47, str.length() - 2)) + AgentHeaderCreator.AGENT_DIVIDER + str2;
    }
}
