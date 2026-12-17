package w9;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import b8.n;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import n9.g;
import n9.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f44130a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f44131b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f44132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f44133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f44134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f44135f;

    public static String a(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = (bArr[i11] & 240) >>> 4;
            char[] cArr = f44130a;
            sb2.append(cArr[i12]);
            sb2.append(cArr[bArr[i11] & 15]);
        }
        return sb2.toString();
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }

    public static byte[] c(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo packageInfoE = y9.b.a(context).e(str, 64);
        Signature[] signatureArr = packageInfoE.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            int i11 = 0;
            while (true) {
                if (i11 >= 2) {
                    messageDigest = null;
                    break;
                }
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        break;
                    }
                    i11++;
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            if (messageDigest != null) {
                return messageDigest.digest(packageInfoE.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static boolean d(Context context, int i11) {
        if (h(context, i11, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                h hVarA = h.a(context);
                hVarA.getClass();
                return packageInfo != null && (h.c(packageInfo, false) || (h.c(packageInfo, true) && g.a(hVarA.f29957a)));
            } catch (PackageManager.NameNotFoundException unused) {
                Log.isLoggable("UidVerifier", 3);
            }
        }
        return false;
    }

    public static boolean e(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f44132c == null) {
            f44132c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f44132c.booleanValue();
        if (f44133d == null) {
            f44133d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f44133d.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    public static List f(Object... objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? Collections.unmodifiableList(Arrays.asList(objArr)) : Collections.singletonList(objArr[0]);
        }
        return Collections.EMPTY_LIST;
    }

    public static int[] g(LinkedHashSet linkedHashSet) {
        int i11 = 0;
        if (linkedHashSet.isEmpty()) {
            return new int[0];
        }
        int[] iArr = new int[linkedHashSet.size()];
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            iArr[i11] = ((Integer) it.next()).intValue();
            i11++;
        }
        return iArr;
    }

    public static boolean h(Context context, int i11, String str) {
        n nVarA = y9.b.a(context);
        nVarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) nVarA.f2547b.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i11, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
