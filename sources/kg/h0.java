package kg;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.huawei.hms.network.embedded.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {
    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService(m2.f12812b);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = p40.s.f34277b;
        }
        ArrayList arrayListU = p40.p.u(runningAppProcesses);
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
        ArrayList arrayList2 = new ArrayList(p40.m.e(arrayList, 10));
        int size2 = arrayList.size();
        while (i12 < size2) {
            Object obj2 = arrayList.get(i12);
            i12++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            String processName = runningAppProcessInfo.processName;
            Intrinsics.checkNotNullExpressionValue(processName, "processName");
            arrayList2.add(new g0(processName, runningAppProcessInfo.pid, runningAppProcessInfo.importance, Intrinsics.areEqual(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public static g0 b(Context context) {
        Object obj;
        String strA;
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
        } while (((g0) obj).f26341b != iMyPid);
        g0 g0Var = (g0) obj;
        if (g0Var != null) {
            return g0Var;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 > 33) {
            strA = Process.myProcessName();
            Intrinsics.checkNotNullExpressionValue(strA, "myProcessName(...)");
        } else if ((i12 < 28 || (strA = Application.getProcessName()) == null) && (strA = w9.c.a()) == null) {
            strA = "";
        }
        return new g0(strA, iMyPid, 0, false);
    }
}
