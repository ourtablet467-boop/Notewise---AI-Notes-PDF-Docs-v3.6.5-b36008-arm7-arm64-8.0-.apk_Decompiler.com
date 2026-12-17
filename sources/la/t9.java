package la;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t9 {
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static h6.j a(byte[] bytes) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        if (bytes.length == 0) {
            return h6.j.f22102b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            int i11 = 0;
            boolean z5 = bArr[0] == ((byte) 16777132) && bArr[1] == ((byte) (-21267));
            byteArrayInputStream.reset();
            if (z5) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i12 = objectInputStream.readInt();
                    while (i11 < i12) {
                        linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        i11++;
                    }
                    objectInputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        be.s1.a(objectInputStream, th2);
                        throw th3;
                    }
                }
            } else {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    short s4 = dataInputStream.readShort();
                    if (s4 != -21521) {
                        throw new IllegalStateException(n2.q.g(s4, "Magic number doesn't match: ").toString());
                    }
                    short s9 = dataInputStream.readShort();
                    if (s9 != 1) {
                        throw new IllegalStateException(n2.q.g(s9, "Unsupported version number: ").toString());
                    }
                    int i13 = dataInputStream.readInt();
                    while (i11 < i13) {
                        linkedHashMap.put(dataInputStream.readUTF(), b(dataInputStream, dataInputStream.readByte()));
                        i11++;
                    }
                    dataInputStream.close();
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        be.s1.a(dataInputStream, th4);
                        throw th5;
                    }
                }
            }
        } catch (IOException unused) {
            int i14 = h6.k.f22105a;
            h6.z.a().getClass();
        } catch (ClassNotFoundException unused2) {
            int i15 = h6.k.f22105a;
            h6.z.a().getClass();
        }
        return new h6.j(linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final Serializable b(DataInputStream dataInputStream, byte b11) throws IOException {
        if (b11 == 0) {
            return null;
        }
        if (b11 == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b11 == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b11 == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b11 == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b11 == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b11 == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b11 == 7) {
            return dataInputStream.readUTF();
        }
        int i11 = 0;
        if (b11 == 8) {
            int i12 = dataInputStream.readInt();
            ?? r11 = new Boolean[i12];
            while (i11 < i12) {
                r11[i11] = Boolean.valueOf(dataInputStream.readBoolean());
                i11++;
            }
            return r11;
        }
        if (b11 == 9) {
            int i13 = dataInputStream.readInt();
            ?? r12 = new Byte[i13];
            while (i11 < i13) {
                r12[i11] = Byte.valueOf(dataInputStream.readByte());
                i11++;
            }
            return r12;
        }
        if (b11 == 10) {
            int i14 = dataInputStream.readInt();
            ?? r13 = new Integer[i14];
            while (i11 < i14) {
                r13[i11] = Integer.valueOf(dataInputStream.readInt());
                i11++;
            }
            return r13;
        }
        if (b11 == 11) {
            int i15 = dataInputStream.readInt();
            ?? r14 = new Long[i15];
            while (i11 < i15) {
                r14[i11] = Long.valueOf(dataInputStream.readLong());
                i11++;
            }
            return r14;
        }
        if (b11 == 12) {
            int i16 = dataInputStream.readInt();
            ?? r15 = new Float[i16];
            while (i11 < i16) {
                r15[i11] = Float.valueOf(dataInputStream.readFloat());
                i11++;
            }
            return r15;
        }
        if (b11 == 13) {
            int i17 = dataInputStream.readInt();
            ?? r16 = new Double[i17];
            while (i11 < i17) {
                r16[i11] = Double.valueOf(dataInputStream.readDouble());
                i11++;
            }
            return r16;
        }
        if (b11 != 14) {
            throw new IllegalStateException(n2.q.g(b11, "Unsupported type "));
        }
        int i18 = dataInputStream.readInt();
        ?? r17 = new String[i18];
        while (i11 < i18) {
            String utf = dataInputStream.readUTF();
            if (Intrinsics.areEqual(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                utf = null;
            }
            r17[i11] = utf;
            i11++;
        }
        return r17;
    }

    public static byte[] c(h6.j data) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(data.f22103a.size());
                for (Map.Entry entry : data.f22103a.entrySet()) {
                    d(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                Intrinsics.checkNotNull(byteArray);
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    be.s1.a(dataOutputStream, th2);
                    throw th3;
                }
            }
        } catch (IOException unused) {
            int i11 = h6.k.f22105a;
            h6.z.a().getClass();
            return new byte[0];
        }
    }

    public static final void d(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        int i11;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                throw new IllegalArgumentException("Unsupported value type " + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName());
            }
            Object[] objArr = (Object[]) obj;
            i50.c orCreateKotlinClass = Reflection.getOrCreateKotlinClass(objArr.getClass());
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean[].class))) {
                i11 = 8;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte[].class))) {
                i11 = 9;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer[].class))) {
                i11 = 10;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long[].class))) {
                i11 = 11;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float[].class))) {
                i11 = 12;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double[].class))) {
                i11 = 13;
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + Reflection.getOrCreateKotlinClass(objArr.getClass()).getQualifiedName());
                }
                i11 = 14;
            }
            dataOutputStream.writeByte(i11);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i11 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i11 == 9) {
                    Byte b11 = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b11 != null ? b11.byteValue() : (byte) 0);
                } else if (i11 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i11 == 11) {
                    Long l11 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l11 != null ? l11.longValue() : 0L);
                } else if (i11 == 12) {
                    Float f10 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f10 != null ? f10.floatValue() : 0.0f);
                } else if (i11 == 13) {
                    Double d11 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d11 != null ? d11.doubleValue() : 0.0d);
                } else if (i11 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }
}
