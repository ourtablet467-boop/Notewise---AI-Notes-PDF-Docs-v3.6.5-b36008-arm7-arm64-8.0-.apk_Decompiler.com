package df;

import android.content.res.TypedArray;
import android.graphics.PointF;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ErrorInfo;
import io.realm.n0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import na.nd;
import rs.tYZV.rDwfgPvJwavdOj;
import xh.ILq.ctspoNwSI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class f {
    public static final PointF a(int i11) {
        int iE = z.d.e(i11);
        if (iE == 0) {
            return new PointF(0.0f, 0.0f);
        }
        if (iE == 1) {
            return new PointF(1.0f, 0.0f);
        }
        if (iE == 2) {
            return new PointF(1.0f, 1.0f);
        }
        if (iE == 3) {
            return new PointF(0.0f, 1.0f);
        }
        throw new IncompatibleClassChangeError();
    }

    public static /* synthetic */ boolean b(int i11) {
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return false;
        }
        if (i11 == 4 || i11 == 5) {
            return true;
        }
        throw null;
    }

    public static int c(int i11, int i12, long j11) {
        return (Long.hashCode(j11) + i11) * i12;
    }

    public static long d(n0 n0Var, Class cls, long j11) {
        return n0Var.d1(cls).c() + j11;
    }

    public static AblyException e(int i11, int i12, String str) {
        return AblyException.fromErrorInfo(new ErrorInfo(str, i11, i12));
    }

    public static ClassCastException f(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String g(char c8, String str, String str2) {
        return str + str2 + c8;
    }

    public static String h(int i11, int i12, String str) {
        return str.substring(i12, str.length() - i11);
    }

    public static String i(int i11, String str, String str2, Object[] objArr) {
        String str3 = String.format(str, Arrays.copyOf(objArr, i11));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        return str3;
    }

    public static String j(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.C());
        return sb2.toString();
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String m(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String n(StringBuilder sb2, boolean z5, String str) {
        sb2.append(z5);
        sb2.append(str);
        return sb2.toString();
    }

    public static StringBuilder o(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static void p(int i11, LinearLayout linearLayout) {
        nd.b(linearLayout, new u4.a(i11));
    }

    public static /* synthetic */ void q(io.realm.internal.o oVar) {
        throw new ClassCastException();
    }

    public static /* synthetic */ void r(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z5 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z5) {
                    executorService.shutdownNow();
                    z5 = true;
                }
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    public static void s(String str, long j11, String str2, StringBuilder sb2) {
        sb2.append(str + j11 + str2);
    }

    public static boolean t(Bundle bundle, Class cls, String str) {
        bundle.setClassLoader(cls.getClassLoader());
        return bundle.containsKey(str);
    }

    public static /* synthetic */ String v(int i11) {
        if (i11 != 1) {
            return i11 != 2 ? "null" : "PLAINTEXT";
        }
        return "TLS";
    }

    public static /* synthetic */ String w(int i11) {
        if (i11 != 1) {
            return i11 != 2 ? ctspoNwSI.mMOrriyWU : "OUTBOUND";
        }
        return "INBOUND";
    }

    public static /* synthetic */ String x(int i11) {
        if (i11 == 1) {
            return "CONTAINS_ALL";
        }
        if (i11 == 2) {
            return "ADD_ALL";
        }
        if (i11 != 3) {
            return i11 != 4 ? "null" : "RETAIN_ALL";
        }
        return "REMOVE_ALL";
    }

    public static /* synthetic */ String y(int i11) {
        if (i11 == 1) {
            return "NOTEWISE_AI";
        }
        if (i11 == 2) {
            return "SYNC_AND_COLLABORATION";
        }
        if (i11 != 3) {
            return i11 != 4 ? "null" : "CAPACITY_AND_LIMITS";
        }
        return "ADVANCED_CREATION_TOOLS";
    }

    public static /* synthetic */ String u(int i11) {
        switch (i11) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return rDwfgPvJwavdOj.xWw;
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
