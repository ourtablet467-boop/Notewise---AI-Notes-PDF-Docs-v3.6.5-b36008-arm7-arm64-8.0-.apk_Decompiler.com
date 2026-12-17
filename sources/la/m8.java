package la;

import android.os.Parcel;
import android.os.Process;
import androidx.datastore.core.DirectBootUsageException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import na.qc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m8 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final Exception a(String str, FileNotFoundException exception) throws IllegalAccessException, InvocationTargetException {
        int i11;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(exception, "<this>");
        boolean zAreEqual = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            try {
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                Process.myUserHandle().writeToParcel(parcelObtain, zAreEqual ? 1 : 0);
                parcelObtain.setDataPosition(zAreEqual ? 1 : 0);
                i11 = parcelObtain.readInt();
            } catch (Throwable unused) {
                i11 = zAreEqual ? 1 : 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i11 + ".ce_available", "false");
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            zAreEqual = Intrinsics.areEqual((String) objInvoke, "true");
        } catch (Throwable th2) {
            qc.a(exception, th2);
        }
        if (zAreEqual || str == null) {
            return exception;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return exception;
        } catch (IOException unused2) {
            return new DirectBootUsageException(exception);
        } finally {
            file.delete();
        }
    }
}
