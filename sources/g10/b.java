package g10;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.BiConsumer;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f19834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19835c;

    public b(Object[] objArr) {
        this.f19834b = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    public static void b(Object[] objArr, int i11, int i12, Object[] objArr2, Comparator comparator) {
        int iCompare;
        if (i12 - i11 <= 2) {
            return;
        }
        int i13 = ((i12 + i11) / 4) * 2;
        b(objArr2, i11, i13, objArr, comparator);
        b(objArr2, i13, i12, objArr, comparator);
        int i14 = i11;
        int i15 = i13;
        while (i11 < i12) {
            if (i14 >= i13 - 1) {
                objArr2[i11] = objArr[i15];
                objArr2[i11 + 1] = objArr[i15 + 1];
                i15 += 2;
            } else {
                if (i15 < i12 - 1) {
                    Object obj = objArr[i14];
                    Object obj2 = objArr[i15];
                    if (obj == null) {
                        iCompare = obj2 == null ? 0 : -1;
                    } else {
                        iCompare = obj2 == null ? 1 : comparator.compare(obj, obj2);
                    }
                    if (iCompare > 0) {
                        objArr2[i11] = objArr[i15];
                        objArr2[i11 + 1] = objArr[i15 + 1];
                        i15 += 2;
                    }
                }
                objArr2[i11] = objArr[i14];
                objArr2[i11 + 1] = objArr[i14 + 1];
                i14 += 2;
            }
            i11 += 2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return Arrays.equals(this.f19834b, ((b) obj).f19834b);
        }
        return false;
    }

    public final void forEach(BiConsumer biConsumer) {
        if (biConsumer == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            Object[] objArr = this.f19834b;
            if (i11 >= objArr.length) {
                return;
            }
            biConsumer.accept(objArr[i11], objArr[i11 + 1]);
            i11 += 2;
        }
    }

    public final int hashCode() {
        int i11 = this.f19835c;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = Arrays.hashCode(this.f19834b) ^ 1000003;
        this.f19835c = iHashCode;
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f19834b.length == 0;
    }

    public final int size() {
        return this.f19834b.length / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        int i11 = 0;
        while (true) {
            Object[] objArr = this.f19834b;
            if (i11 >= objArr.length) {
                break;
            }
            Object obj = objArr[i11 + 1];
            String strK = obj instanceof String ? q.k(new StringBuilder("\""), (String) obj, '\"') : obj.toString();
            sb2.append(objArr[i11]);
            sb2.append("=");
            sb2.append(strK);
            sb2.append(", ");
            i11 += 2;
        }
        if (sb2.length() > 1) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Object[] objArr, Comparator comparator) {
        c.a("You must provide an even number of key/value pair arguments.", objArr.length % 2 == 0);
        if (objArr.length != 0) {
            Object[] objArr2 = new Object[objArr.length];
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            b(objArr2, 0, objArr.length, objArr, comparator);
            Object obj = null;
            int i11 = 0;
            for (int i12 = 0; i12 < objArr.length; i12 += 2) {
                Object obj2 = objArr[i12];
                Object obj3 = objArr[i12 + 1];
                if (obj2 != null) {
                    if (obj != null && comparator.compare(obj2, obj) == 0) {
                        i11 -= 2;
                    }
                    if (obj3 == null) {
                        obj = null;
                    } else {
                        int i13 = i11 + 1;
                        objArr[i11] = obj2;
                        i11 += 2;
                        objArr[i13] = obj3;
                        obj = obj2;
                    }
                }
            }
            if (objArr.length != i11) {
                Object[] objArr3 = new Object[i11];
                System.arraycopy(objArr, 0, objArr3, 0, i11);
                objArr = objArr3;
            }
        }
        this(objArr);
    }
}
