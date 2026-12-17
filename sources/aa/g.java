package aa;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ClassLoader f261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Thread f262b;

    public static void a(ResultReceiver resultReceiver, String errName, String errMsg) {
        Intrinsics.checkNotNullParameter(resultReceiver, "<this>");
        Intrinsics.checkNotNullParameter(errName, "errName");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", errName);
        bundle.putString("EXCEPTION_MESSAGE", errMsg);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
    }

    public static void b(ResultReceiver resultReceiver, int i11, int i12, Intent intent) {
        Intrinsics.checkNotNullParameter(resultReceiver, "<this>");
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", false);
        bundle.putInt("ACTIVITY_REQUEST_CODE", i11);
        bundle.putParcelable("RESULT_DATA", intent);
        resultReceiver.send(i12, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e1 A[PHI: r1
      0x00e1: PHI (r1v4 ??) = (r1v20 ??), (r1v21 ??) binds: [B:7:0x0010, B:49:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.ThreadGroup] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.ThreadGroup] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static synchronized ClassLoader c() {
        ?? r11;
        SecurityException e10;
        Object obj;
        Object obj2;
        ?? r12;
        ?? threadGroup;
        try {
            if (f261a == null) {
                Thread thread = f262b;
                ClassLoader contextClassLoader = null;
                if (thread != null) {
                    r11 = thread;
                    synchronized (r11) {
                        try {
                            try {
                                contextClassLoader = f262b.getContextClassLoader();
                            } catch (SecurityException e11) {
                                new StringBuilder(String.valueOf(e11.getMessage()).length() + 41);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    f261a = contextClassLoader;
                } else {
                    ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                    if (threadGroup2 == null) {
                        r11 = thread;
                        r12 = contextClassLoader;
                    } else {
                        r11 = thread;
                        synchronized (Void.class) {
                            try {
                                try {
                                    int iActiveGroupCount = threadGroup2.activeGroupCount();
                                    ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                    threadGroup2.enumerate(threadGroupArr);
                                    int i11 = 0;
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= iActiveGroupCount) {
                                            threadGroup = contextClassLoader;
                                            break;
                                        }
                                        ThreadGroup threadGroup3 = threadGroupArr[i12];
                                        if ("dynamiteLoader".equals(threadGroup3.getName())) {
                                            threadGroup = threadGroup3;
                                            break;
                                        }
                                        i12++;
                                    }
                                    if (threadGroup == 0) {
                                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                    }
                                    int iActiveCount = threadGroup.activeCount();
                                    Thread[] threadArr = new Thread[iActiveCount];
                                    threadGroup.enumerate(threadArr);
                                    while (true) {
                                        if (i11 >= iActiveCount) {
                                            obj = contextClassLoader;
                                            break;
                                        }
                                        Thread thread2 = threadArr[i11];
                                        if ("GmsDynamite".equals(thread2.getName())) {
                                            obj = thread2;
                                            break;
                                        }
                                        i11++;
                                    }
                                    if (obj == null) {
                                        try {
                                            f fVar = new f((ThreadGroup) threadGroup, "GmsDynamite");
                                            try {
                                                fVar.setContextClassLoader(contextClassLoader);
                                                fVar.start();
                                                obj2 = fVar;
                                            } catch (SecurityException e12) {
                                                e10 = e12;
                                                obj = fVar;
                                                new StringBuilder(String.valueOf(e10.getMessage()).length() + 39);
                                                obj2 = obj;
                                            }
                                        } catch (SecurityException e13) {
                                            e10 = e13;
                                            obj = obj;
                                        }
                                    } else {
                                        obj2 = obj;
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            } catch (SecurityException e14) {
                                e10 = e14;
                                obj = contextClassLoader;
                            }
                        }
                        r12 = obj2;
                    }
                    f262b = r12;
                    r11 = r12;
                    if (r12 != 0) {
                        r11 = thread;
                        synchronized (r11) {
                            contextClassLoader = f262b.getContextClassLoader();
                        }
                    }
                    f261a = contextClassLoader;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f261a;
    }
}
