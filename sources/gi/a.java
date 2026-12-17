package gi;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import la.v8;
import la.w8;
import la.x8;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f20607a = Uri.parse("content://com.huawei.hwid");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f20608b = {"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", PackageConstants.SERVICES_SIGNATURE_V3};

    public static String a(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.createDeviceProtectedStorageContext().getFilesDir());
        return a2.b.k(sb2, File.separator, "aegis");
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & MessagePack.Code.EXT_TIMESTAMP);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void c(ByteArrayInputStream byteArrayInputStream, Context context) throws Throwable {
        String strA = a(context);
        if (!new File(strA).exists() && !TextUtils.isEmpty(strA)) {
            File file = new File(strA);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        File file2 = new File(strA, "hmsrootcas.bks");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[ModuleCopy.f10510b];
                while (true) {
                    int i11 = byteArrayInputStream.read(bArr, 0, ModuleCopy.f10510b);
                    if (i11 == -1) {
                        w8.a(fileOutputStream2);
                        return;
                    }
                    fileOutputStream2.write(bArr, 0, i11);
                }
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                w8.a(fileOutputStream);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                w8.a(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static byte[] d(Context context, String str) {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                return packageInfo.signatures[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
        } catch (Exception e11) {
            e11.getMessage();
        }
        return new byte[0];
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void e(Context context) throws Throwable {
        InputStream inputStreamOpenInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        String strB = "";
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.withAppendedPath(f20607a, "files/hmsrootcas.bks"));
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = inputStreamOpenInputStream.read(bArr);
                            if (i11 <= -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i11);
                            }
                            e.getMessage();
                            w8.a(inputStreamOpenInputStream);
                            w8.a(byteArrayOutputStream);
                            w8.a(byteArrayInputStream);
                            return;
                        }
                        byteArrayOutputStream.flush();
                        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        try {
                            String string = c.a(context).getString("bks_hash", strB);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            if (byteArray != null) {
                                try {
                                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                    messageDigest.update(byteArray);
                                    strB = b(messageDigest.digest());
                                } catch (NoSuchAlgorithmException unused) {
                                }
                            }
                            if (!h(context) || !string.equals(strB)) {
                                c(byteArrayInputStream2, context);
                                c.a(context).edit().putString("bks_hash", strB).apply();
                            }
                            w8.a(inputStreamOpenInputStream);
                            w8.a(byteArrayOutputStream);
                            w8.a(byteArrayInputStream2);
                        } catch (Exception e10) {
                            e = e10;
                            byteArrayInputStream = byteArrayInputStream2;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayInputStream = byteArrayInputStream2;
                            w8.a(inputStreamOpenInputStream);
                            w8.a(byteArrayOutputStream);
                            w8.a(byteArrayInputStream);
                            throw th;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
                w8.a(inputStreamOpenInputStream);
                w8.a(byteArrayOutputStream);
                w8.a(byteArrayInputStream);
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            inputStreamOpenInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            inputStreamOpenInputStream = null;
        }
    }

    public static boolean f(String str) {
        int i11;
        boolean z5 = false;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = "4.0.2.300".split("\\.");
            int length = strArrSplit.length;
            int length2 = strArrSplit2.length;
            int iMax = Math.max(length, length2);
            int i12 = 0;
            while (i12 < iMax) {
                if (i12 < length) {
                    try {
                        i11 = Integer.parseInt(strArrSplit[i12]);
                    } catch (Exception e10) {
                        e10.getMessage();
                        if (i12 >= length2) {
                            z5 = true;
                        }
                        return z5;
                    }
                } else {
                    i11 = 0;
                }
                int i13 = i12 < length2 ? Integer.parseInt(strArrSplit2[i12]) : 0;
                if (i11 >= i13) {
                    if (i11 > i13) {
                        break;
                    }
                    i12++;
                }
            }
            return true;
        }
        return false;
    }

    public static String g(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return b(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e10) {
            e10.getMessage();
            return "";
        }
    }

    public static boolean h(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a(context));
        return new File(a2.b.k(sb2, File.separator, "hmsrootcas.bks")).exists();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized FileInputStream i(Context context) {
        if (context != null) {
            try {
                v8.a(context);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Context context2 = v8.f27588a;
        if (context2 == null) {
            return null;
        }
        if (!f(x8.a("com.huawei.hwid")) && !f(x8.a(PackageConstants.SERVICES_PACKAGE_ALL_SCENE))) {
            x8.a("com.huawei.hwid");
            return null;
        }
        byte[] bArrD = d(context2, "com.huawei.hwid");
        String[] strArr = f20608b;
        int length = strArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                if (PackageConstants.SERVICES_SIGNATURE_V3.equalsIgnoreCase(g(d(context2, PackageConstants.SERVICES_PACKAGE_ALL_SCENE)))) {
                    break;
                }
                return null;
            }
            if (strArr[i11].equalsIgnoreCase(g(bArrD))) {
                break;
            }
            i11++;
        }
        e(context2);
        return j(context2);
    }

    public static FileInputStream j(Context context) {
        if (h(context)) {
            try {
                return new FileInputStream(a(context) + File.separator + "hmsrootcas.bks");
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
