package cf;

import com.google.firebase.firestore.FirebaseFirestoreException;
import f00.k1;
import io.grpc.StatusException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a2.f f4258a;

    static {
        new SecureRandom();
        f4258a = new a2.f(19);
    }

    public static Object a(Iterator it) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static ArrayList b(Object obj, Object obj2, Object... objArr) {
        if (objArr.length % 2 == 1) {
            throw new IllegalArgumentException("Missing value in call to update().  There must be an even number of arguments that alternate between field names and values");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        arrayList.add(obj2);
        Collections.addAll(arrayList, objArr);
        for (int i11 = 0; i11 < arrayList.size(); i11 += 2) {
            Object obj3 = arrayList.get(i11);
            if (!(obj3 instanceof String) && !(obj3 instanceof re.p)) {
                throw new IllegalArgumentException("Excepted field name at argument position " + (i11 + 2) + " but got " + obj3 + " in call to update.  The arguments to update should alternate between field names and values");
            }
        }
        return arrayList;
    }

    public static int c(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i11 = 0; i11 < iMin; i11++) {
            int i12 = bArr[i11] & MessagePack.Code.EXT_TIMESTAMP;
            int i13 = bArr2[i11] & MessagePack.Code.EXT_TIMESTAMP;
            if (i12 < i13) {
                return -1;
            }
            if (i12 > i13) {
                return 1;
            }
        }
        return Integer.compare(bArr.length, bArr2.length);
    }

    public static int d(com.google.protobuf.m mVar, com.google.protobuf.m mVar2) {
        int iMin = Math.min(mVar.size(), mVar2.size());
        for (int i11 = 0; i11 < iMin; i11++) {
            int iC = mVar.c(i11) & MessagePack.Code.EXT_TIMESTAMP;
            int iC2 = mVar2.c(i11) & MessagePack.Code.EXT_TIMESTAMP;
            if (iC < iC2) {
                return -1;
            }
            if (iC > iC2) {
                return 1;
            }
        }
        return Integer.compare(mVar.size(), mVar2.size());
    }

    public static int e(String str, String str2) {
        if (str == str2) {
            return 0;
        }
        int iMin = Math.min(str.length(), str2.length());
        for (int i11 = 0; i11 < iMin; i11++) {
            char cCharAt = str.charAt(i11);
            char cCharAt2 = str2.charAt(i11);
            if (cCharAt != cCharAt2) {
                if (Character.isSurrogate(cCharAt) == Character.isSurrogate(cCharAt2)) {
                    return Character.compare(cCharAt, cCharAt2);
                }
                return Character.isSurrogate(cCharAt) ? 1 : -1;
            }
        }
        return Integer.compare(str.length(), str2.length());
    }

    public static FirebaseFirestoreException f(k1 k1Var) {
        k1Var.getClass();
        StatusException statusException = new StatusException(k1Var);
        return new FirebaseFirestoreException(statusException.getMessage(), (re.w) re.w.f38148j.get(k1Var.f18825a.f18809b, re.w.UNKNOWN), statusException);
    }

    public static StringBuilder g(int i11, CharSequence charSequence, String str) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 != 0) {
            sb2.append(charSequence);
            for (int i12 = 1; i12 < i11; i12++) {
                sb2.append((CharSequence) str);
                sb2.append(charSequence);
            }
        }
        return sb2;
    }

    public static String h(com.google.protobuf.m mVar) {
        int size = mVar.size();
        StringBuilder sb2 = new StringBuilder(size * 2);
        for (int i11 = 0; i11 < size; i11++) {
            byte bC = mVar.c(i11);
            sb2.append(Character.forDigit((bC & MessagePack.Code.EXT_TIMESTAMP) >>> 4, 16));
            sb2.append(Character.forDigit(bC & 15, 16));
        }
        return sb2.toString();
    }
}
