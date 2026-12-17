package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzcq;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i1 f28814e = new i1(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f28817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f28818d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m1(Class cls) {
        this.f28815a = 0;
        this.f28816b = new HashMap();
        this.f28817c = new HashMap();
        this.f28818d = new HashMap();
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i11 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i11] = field;
                    i11++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i11);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r11 = (Enum) field2.get(null);
                String strName = r11.name();
                String string = r11.toString();
                j0 j0Var = (j0) field2.getAnnotation(j0.class);
                if (j0Var != null) {
                    strName = j0Var.zza();
                    for (String str : j0Var.zzb()) {
                        ((HashMap) this.f28816b).put(str, r11);
                    }
                }
                ((HashMap) this.f28816b).put(strName, r11);
                ((HashMap) this.f28817c).put(string, r11);
                ((HashMap) this.f28818d).put(r11, strName);
            }
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // ma.g0
    public final Object a(k2 k2Var) throws IOException {
        int i11;
        switch (this.f28815a) {
            case 0:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                String strS0 = k2Var.S0();
                Enum r11 = (Enum) ((HashMap) this.f28816b).get(strS0);
                return r11 != null ? r11 : (Enum) ((HashMap) this.f28817c).get(strS0);
            default:
                int iB1 = k2Var.b1();
                if (iB1 == 9) {
                    k2Var.X0();
                    return null;
                }
                Map map = (Map) ((b1) this.f28818d).zza();
                if (iB1 == 1) {
                    k2Var.T0();
                    while (true) {
                        if (!k2Var.Z0()) {
                            k2Var.V0();
                            break;
                        }
                        k2Var.T0();
                        Object objA = ((h2) this.f28816b).f28754b.a(k2Var);
                        if (map.put(objA, ((h2) this.f28817c).f28754b.a(k2Var)) != null) {
                            throw new zzcq("duplicate key: ".concat(String.valueOf(objA)));
                        }
                        k2Var.V0();
                    }
                } else {
                    k2Var.U0();
                    while (true) {
                        if (k2Var.Z0()) {
                            l1.f28799d.getClass();
                            int iV0 = k2Var.f28787i;
                            if (iV0 == 0) {
                                iV0 = k2Var.v0();
                            }
                            if (iV0 == 13) {
                                i11 = 9;
                            } else if (iV0 == 12) {
                                i11 = 8;
                            } else {
                                if (iV0 != 14) {
                                    throw k2Var.f1("a name");
                                }
                                i11 = 10;
                            }
                            k2Var.f28787i = i11;
                            Object objA2 = ((h2) this.f28816b).f28754b.a(k2Var);
                            if (map.put(objA2, ((h2) this.f28817c).f28754b.a(k2Var)) != null) {
                                throw new zzcq("duplicate key: ".concat(String.valueOf(objA2)));
                            }
                        } else {
                            k2Var.W0();
                        }
                    }
                }
                return map;
        }
    }

    public m1(k1 k1Var, h2 h2Var, h2 h2Var2, b1 b1Var) {
        this.f28815a = 1;
        this.f28816b = h2Var;
        this.f28817c = h2Var2;
        this.f28818d = b1Var;
    }
}
