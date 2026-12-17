package a2;

import android.content.res.TypedArray;
import android.graphics.Paint;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import j3.g0;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import k2.s;
import k2.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static int a(int i11, float f10, int i12) {
        return (Float.hashCode(f10) + i11) * i12;
    }

    public static int b(int i11, int i12, String str) {
        return (Objects.hashCode(str) + i11) * i12;
    }

    public static Paint c(boolean z5, boolean z11) {
        Paint paint = new Paint();
        paint.setAntiAlias(z5);
        paint.setDither(z11);
        return paint;
    }

    public static Object d(int i11, List list) {
        return list.get(list.size() - i11);
    }

    public static String e(int i11, String str, int i12, String str2) {
        return str + i11 + str2 + i12;
    }

    public static String f(int i11, String str, String str2) {
        return str + i11 + str2;
    }

    public static String g(int i11, String str, StringBuilder sb2) {
        sb2.append(i11);
        sb2.append(str);
        return sb2.toString();
    }

    public static String h(long j11, String str, String str2) {
        return str + j11 + str2;
    }

    public static String i(Object obj, String str) {
        return str + obj;
    }

    public static String j(StringBuilder sb2, long j11, String str) {
        sb2.append(j11);
        sb2.append(str);
        return sb2.toString();
    }

    public static String k(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String l(StringBuilder sb2, boolean z5, char c8) {
        sb2.append(z5);
        sb2.append(c8);
        return sb2.toString();
    }

    public static StringBuilder m(int i11, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i11);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder n(int i11, String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i11);
        sb2.append(str4);
        return sb2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ void o(int i11, String str) {
        if (i11 == 0) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ void p(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void q(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    public static void r(s sVar, g0 g0Var) {
        g0Var.c(new t(sVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ void s(p5.c cVar) throws Exception {
        if (cVar instanceof AutoCloseable) {
            cVar.close();
            return;
        }
        if (!(cVar instanceof ExecutorService)) {
            if (cVar instanceof TypedArray) {
                ((TypedArray) cVar).recycle();
                return;
            } else if (cVar instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) cVar).release();
                return;
            } else {
                if (!(cVar instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) cVar).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) cVar;
        if (executorService == ForkJoinPool.commonPool()) {
            return;
        }
        boolean zIsTerminated = executorService.isTerminated();
        if (!zIsTerminated) {
            executorService.shutdown();
            boolean z5 = false;
            loop0: while (true) {
                while (true) {
                    if (zIsTerminated) {
                        break loop0;
                    }
                    try {
                        zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused) {
                        if (!z5) {
                            executorService.shutdownNow();
                            z5 = true;
                        }
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ String t(int i11) {
        switch (i11) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }
}
