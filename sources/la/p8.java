package la;

import androidx.datastore.core.CorruptionException;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p8 {
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static final Object a(File file, d50.a aVar, v40.c cVar) throws IOException {
        g1.m0 m0Var;
        if (cVar instanceof g1.m0) {
            m0Var = (g1.m0) cVar;
            int i11 = m0Var.f19730d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                m0Var.f19730d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                m0Var = new g1.m0(cVar);
            }
        } else {
            m0Var = new g1.m0(cVar);
        }
        Object obj = m0Var.f19729c;
        Object obj2 = u40.a.f40975b;
        int i12 = m0Var.f19730d;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                File file2 = m0Var.f19728b;
                sc.b(obj);
                return obj;
            }
            sc.b(obj);
            m0Var.f19728b = file;
            m0Var.f19730d = 1;
            Object objInvoke = aVar.invoke(m0Var);
            return objInvoke == obj2 ? obj2 : objInvoke;
        } catch (IOException cause) {
            if (cause instanceof CorruptionException) {
                throw cause;
            }
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(cause, "cause");
            if (!file.exists()) {
                throw n8.b(file, cause);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.canWrite()) {
                        throw n8.b(file, cause);
                    }
                    throw n8.b(file, cause);
                }
                if (file.canWrite()) {
                    throw n8.b(file, cause);
                }
                throw n8.b(file, cause);
            }
            if (file.canRead()) {
                if (file.canWrite()) {
                    throw n8.b(file, cause);
                }
                throw n8.b(file, cause);
            }
            if (file.canWrite()) {
                throw n8.b(file, cause);
            }
            throw n8.b(file, cause);
        }
    }
}
