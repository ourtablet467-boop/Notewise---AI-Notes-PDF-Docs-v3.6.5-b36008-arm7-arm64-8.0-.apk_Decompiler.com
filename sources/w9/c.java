package w9;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.internal.common.zzy;
import gf.h;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import la.ba;
import la.z9;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f44136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f44137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f44138c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a() {
        BufferedReader bufferedReader;
        String strTrim;
        if (f44136a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f44136a = Application.getProcessName();
            } else {
                int iMyPid = f44137b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f44137b = iMyPid;
                }
                BufferedReader bufferedReader2 = null;
                if (iMyPid <= 0) {
                    strTrim = bufferedReader2;
                } else {
                    try {
                        try {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                            sb2.append("/proc/");
                            sb2.append(iMyPid);
                            sb2.append("/cmdline");
                            String string = sb2.toString();
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                bufferedReader = new BufferedReader(new FileReader(string));
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                try {
                                    String line = bufferedReader.readLine();
                                    e0.g(line);
                                    strTrim = line.trim();
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    strTrim = bufferedReader2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader2 = bufferedReader;
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th3;
                            }
                        } catch (IOException unused3) {
                            strTrim = bufferedReader2;
                        }
                    } catch (IOException unused4) {
                        bufferedReader = bufferedReader2;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                f44136a = strTrim;
            }
        }
        return f44136a;
    }

    public static boolean b() {
        Boolean boolValueOf = f44138c;
        if (boolValueOf == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objA = z9.a(Process.class, "isIsolated", new h[0]);
                    Object[] objArr = new Object[0];
                    if (objA == null) {
                        throw new zzy(ba.a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objA;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f44138c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
