package h6;

import android.content.Context;
import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {
    public abstract y a(Context context, String str, WorkerParameters workerParameters);

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final y b(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        y yVarA = a(appContext, workerClassName, workerParameters);
        if (yVarA == null) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(workerClassName).asSubclass(y.class);
                Intrinsics.checkNotNull(clsAsSubclass);
                try {
                    Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(appContext, workerParameters);
                    Intrinsics.checkNotNull(objNewInstance);
                    yVarA = (y) objNewInstance;
                } catch (Throwable th2) {
                    z zVarA = z.a();
                    int i11 = o0.f22120a;
                    zVarA.getClass();
                    throw th2;
                }
            } catch (Throwable th3) {
                z zVarA2 = z.a();
                int i12 = o0.f22120a;
                zVarA2.getClass();
                throw th3;
            }
        }
        if (!yVarA.isUsed()) {
            return yVarA;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
