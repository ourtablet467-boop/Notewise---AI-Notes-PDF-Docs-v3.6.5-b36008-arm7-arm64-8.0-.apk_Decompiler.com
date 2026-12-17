package s0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import com.huawei.hms.network.ai.a0;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import na.xa;
import oa.v9;
import w.j;
import w.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f38505a = new j(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f38506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f38507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f38508d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new o7.a(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f38506b = threadPoolExecutor;
        f38507c = new Object();
        f38508d = new k(0);
    }

    public static String a(int i11, List list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < list.size(); i12++) {
            sb2.append(((c) list.get(i12)).f38495e);
            sb2.append(a0.f11194n);
            sb2.append(i11);
            if (i12 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static f b(String str, Context context, List list, int i11) {
        int i12;
        Typeface typefaceB;
        j jVar = f38505a;
        Trace.beginSection(v9.c("getFontSync"));
        try {
            Typeface typeface = (Typeface) jVar.c(str);
            if (typeface != null) {
                f fVar = new f(typeface);
                Trace.endSection();
                return fVar;
            }
            try {
                a8.a aVarA = b.a(context, list);
                List list2 = (List) aVarA.f195d;
                int i13 = aVarA.f194c;
                if (i13 == 0) {
                    h[] hVarArr = (h[]) list2.get(0);
                    if (hVarArr == null || hVarArr.length == 0) {
                        i12 = 1;
                    } else {
                        int length = hVarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                i12 = 0;
                                break;
                            }
                            int i15 = hVarArr[i14].f38513e;
                            if (i15 != 0) {
                                if (i15 >= 0) {
                                    i12 = i15;
                                    break;
                                }
                                i12 = -3;
                                break;
                            }
                            i14++;
                        }
                    }
                } else {
                    if (i13 != 1) {
                        i12 = -3;
                        break;
                    }
                    i12 = -2;
                }
                if (i12 != 0) {
                    f fVar2 = new f(i12);
                    Trace.endSection();
                    return fVar2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    h[] hVarArr2 = (h[]) list2.get(0);
                    xa xaVar = m0.e.f28197a;
                    Trace.beginSection(v9.c("TypefaceCompat.createFromFontInfo"));
                    try {
                        typefaceB = m0.e.f28197a.b(context, hVarArr2, i11);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } else {
                    xa xaVar2 = m0.e.f28197a;
                    Trace.beginSection(v9.c("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceB = m0.e.f28197a.c(context, list2, i11);
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                if (typefaceB == null) {
                    f fVar3 = new f(-3);
                    Trace.endSection();
                    return fVar3;
                }
                jVar.d(str, typefaceB);
                f fVar4 = new f(typefaceB);
                Trace.endSection();
                return fVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                f fVar5 = new f(-1);
                Trace.endSection();
                return fVar5;
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }
}
