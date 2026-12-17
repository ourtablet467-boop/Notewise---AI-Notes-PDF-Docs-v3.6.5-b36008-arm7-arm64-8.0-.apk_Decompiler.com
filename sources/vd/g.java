package vd;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import be.b2;
import be.x0;
import be.y0;
import com.huawei.hms.network.embedded.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p40.m;
import p40.p;
import p40.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f43113a = new g();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService(m2.f12812b);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = s.f34277b;
        }
        ArrayList arrayListU = p.u(runningAppProcesses);
        ArrayList arrayList = new ArrayList();
        int size = arrayListU.size();
        int i12 = 0;
        int i13 = 0;
        loop0: while (true) {
            while (true) {
                if (i13 >= size) {
                    break loop0;
                }
                Object obj = arrayListU.get(i13);
                i13++;
                if (((ActivityManager.RunningAppProcessInfo) obj).uid == i11) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(m.e(arrayList, 10));
        int size2 = arrayList.size();
        while (i12 < size2) {
            Object obj2 = arrayList.get(i12);
            i12++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            x0 x0Var = new x0();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                throw new NullPointerException("Null processName");
            }
            x0Var.f3010a = str2;
            x0Var.f3011b = runningAppProcessInfo.pid;
            byte b11 = (byte) (x0Var.f3014e | 1);
            x0Var.f3012c = runningAppProcessInfo.importance;
            x0Var.f3014e = (byte) (b11 | 2);
            x0Var.f3013d = Intrinsics.areEqual(str2, str);
            x0Var.f3014e = (byte) (x0Var.f3014e | 4);
            arrayList2.add(x0Var.a());
        }
        return arrayList2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b2 b(Context context) {
        Object obj;
        String processName;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        ArrayList arrayListA = a(context);
        int size = arrayListA.size();
        int i11 = 0;
        do {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = arrayListA.get(i11);
            i11++;
        } while (((y0) ((b2) obj)).f3021b != iMyPid);
        b2 b2Var = (b2) obj;
        if (b2Var != null) {
            return b2Var;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 > 33) {
            processName = Process.myProcessName();
            Intrinsics.checkNotNull(processName);
        } else if (i12 < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        Intrinsics.checkNotNullParameter(processName, "processName");
        x0 x0Var = new x0();
        if (processName == null) {
            throw new NullPointerException("Null processName");
        }
        x0Var.f3010a = processName;
        x0Var.f3011b = iMyPid;
        byte b11 = (byte) (x0Var.f3014e | 1);
        x0Var.f3012c = 0;
        x0Var.f3013d = false;
        x0Var.f3014e = (byte) (((byte) (b11 | 2)) | 4);
        y0 y0VarA = x0Var.a();
        Intrinsics.checkNotNullExpressionValue(y0VarA, "build(...)");
        return y0VarA;
    }
}
