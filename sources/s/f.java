package s;

import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import androidx.lifecycle.i0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static boolean a(int i11, int i12) {
        if (i11 == 0) {
            throw null;
        }
        if (i12 != 0 && !z.d.b(i12, i11)) {
            int iE = z.d.e(i11);
            if (iE == 0) {
                if (z.d.b(i12, 6) || z.d.b(i12, 4)) {
                }
                return false;
            }
            if (iE == 1) {
                if (z.d.b(i12, 4) || z.d.b(i12, 5)) {
                }
                return false;
            }
            if (iE == 2) {
                if (z.d.b(i12, 5) || z.d.b(i12, 6)) {
                }
                return false;
            }
            if (iE == 3) {
                if (z.d.b(i12, 1) || z.d.b(i12, 2)) {
                }
                return false;
            }
            if (iE == 4) {
                if (z.d.b(i12, 2) || z.d.b(i12, 3)) {
                }
                return false;
            }
            if (iE != 5) {
                throw new IncompatibleClassChangeError();
            }
            if (z.d.b(i12, 3) || z.d.b(i12, 1)) {
            }
            return false;
        }
        return true;
    }

    public static void b(int i11, float[] fArr, float[] fArr2) {
        int iE = z.d.e(i11);
        if (iE == 0) {
            fArr2[0] = fArr[1] - fArr[5];
            fArr2[1] = fArr[4] - fArr[0];
        } else if (iE == 1) {
            fArr2[0] = fArr[3] - fArr[1];
            fArr2[1] = fArr[0] - fArr[2];
        } else {
            if (iE != 2) {
                return;
            }
            fArr2[0] = fArr[5] - fArr[3];
            fArr2[1] = fArr[2] - fArr[4];
        }
    }

    public static int c(int i11) {
        int iE = z.d.e(i11);
        if (iE == 3) {
            return 0;
        }
        if (iE != 4) {
            return iE != 5 ? -1 : 4;
        }
        return 2;
    }

    public static int d(int i11) {
        int iE = z.d.e(i11);
        int i12 = 3;
        if (iE == 3) {
            return 1;
        }
        if (iE != 4) {
            i12 = 5;
            if (iE != 5) {
                return -1;
            }
        }
        return i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final boolean e(int i11, boolean z5) {
        int iE = z.d.e(i11);
        if (iE != 0) {
            if (iE != 1 && iE != 2) {
                throw new IncompatibleClassChangeError();
            }
            if (!z5) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final boolean f(int i11) {
        int iE = z.d.e(i11);
        if (iE != 0) {
            if (iE == 1) {
                return true;
            }
            if (iE != 2) {
                throw new IncompatibleClassChangeError();
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ int g(int i11) {
        if (i11 == 1) {
            return 1;
        }
        if (i11 == 2) {
            return -1;
        }
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ String h(int i11) {
        if (i11 == 1) {
            return "otel.sdk.exporter.span";
        }
        if (i11 == 2) {
            return "otel.sdk.exporter.metric_data_point";
        }
        if (i11 == 3) {
            return "otel.sdk.exporter.log";
        }
        if (i11 == 4) {
            return "TBD";
        }
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ String i(int i11) {
        if (i11 == 1) {
            return "span";
        }
        if (i11 == 2) {
            return "data_point";
        }
        if (i11 == 3) {
            return "log_record";
        }
        if (i11 == 4) {
            return "TBD";
        }
        throw null;
    }

    public static int j(int i11, int i12, int i13, int i14) {
        return ((i11 + i12) * i13) + i14;
    }

    public static Bundle k(xm.c cVar) {
        cVar.getClass();
        return new Bundle();
    }

    public static e00.b l(vm.h hVar, int i11) {
        return e00.a.a(new vm.e(hVar, i11, 1));
    }

    public static e00.b m(vm.h hVar, vm.d dVar, int i11) {
        return e00.a.a(new vm.c(hVar, dVar, i11));
    }

    public static i50.c n(Class cls, String str, Class cls2, String str2, String str3) {
        Intrinsics.checkNotNullParameter(cls, str);
        i50.c orCreateKotlinClass = Reflection.getOrCreateKotlinClass(cls2);
        Intrinsics.checkNotNullParameter(orCreateKotlinClass, str2);
        Intrinsics.checkNotNullParameter(orCreateKotlinClass, str3);
        return orCreateKotlinClass;
    }

    public static Object o(int i11, f1 f1Var) {
        return f1Var.get(f1Var.size() - i11);
    }

    public static String p(String str, s1.c0 c0Var, String str2) {
        return str + c0Var + str2;
    }

    public static String q(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static HashMap r(Class cls, pe.a aVar) {
        HashMap map = new HashMap();
        map.put(cls, aVar);
        return map;
    }

    public static Map s(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void t(MediaMetadataRetriever mediaMetadataRetriever) throws Exception {
        if (mediaMetadataRetriever instanceof AutoCloseable) {
            mediaMetadataRetriever.close();
            return;
        }
        if (!(mediaMetadataRetriever instanceof ExecutorService)) {
            mediaMetadataRetriever.release();
            return;
        }
        ExecutorService executorService = (ExecutorService) mediaMetadataRetriever;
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

    public static void u(i0 i0Var, Object obj) {
        i0Var.l(new gy.a(obj));
    }

    public static void v(Class cls, StringBuilder sb2, String str) {
        sb2.append(cls.getSimpleName());
        sb2.append(str);
    }

    public static void w(ti.c cVar, Class cls, Class cls2, Class cls3, Class cls4) {
        cVar.register(cls).provides(cls2);
        cVar.register(cls3).provides(cls4);
    }

    public static /* synthetic */ String x(int i11) {
        switch (i11) {
            case 1:
                return "NULL_VALUE";
            case 2:
                return "BOOLEAN_VALUE";
            case 3:
                return "INTEGER_VALUE";
            case 4:
                return "DOUBLE_VALUE";
            case 5:
                return "TIMESTAMP_VALUE";
            case 6:
                return "STRING_VALUE";
            case 7:
                return "BYTES_VALUE";
            case 8:
                return "REFERENCE_VALUE";
            case 9:
                return "GEO_POINT_VALUE";
            case 10:
                return "ARRAY_VALUE";
            case 11:
                return "MAP_VALUE";
            case 12:
                return "FIELD_REFERENCE_VALUE";
            case 13:
                return "VARIABLE_REFERENCE_VALUE";
            case 14:
                return "FUNCTION_VALUE";
            case 15:
                return "PIPELINE_VALUE";
            case 16:
                return "VALUETYPE_NOT_SET";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String y(int i11) {
        if (i11 != 1) {
            return i11 != 2 ? "null" : "LATEST";
        }
        return "LEGACY";
    }
}
