package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzck;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x1 implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f29099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f29100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y1 f29101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f29102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29103f;

    public x1(m0 m0Var, int i11, o0 o0Var, y1 y1Var, ArrayList arrayList) {
        this.f29099b = m0Var;
        this.f29103f = i11;
        this.f29100c = o0Var;
        this.f29101d = y1Var;
        this.f29102e = arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void c(Class cls, String str, Field field, Field field2) {
        String name = cls.getName();
        throw new IllegalArgumentException(s.f.q(k2.a.Y("Class ", name, " declares multiple JSON fields named '", str, "'; conflict is caused by fields "), f2.b(field), " and ", f2.b(field2), "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#duplicate-fields"));
    }

    @Override // ma.h0
    public final g0 a(z zVar, j2 j2Var) {
        Class cls = j2Var.f28769a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        t0 t0Var = f2.f28740a;
        if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return new n1(3);
        }
        t0.s(this.f29102e);
        return f2.f28740a.z(cls) ? new w1(cls, b(zVar, j2Var, cls, true)) : new u1(this.f29099b.a(j2Var, true), b(zVar, j2Var, cls, false));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x01d9 A[EDGE_INSN: B:105:0x01d9->B:86:0x01d9 BREAK  A[LOOP:2: B:79:0x01be->B:106:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[LOOP:2: B:79:0x01be->B:106:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:52:0x0121  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0170  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0196  */
    /* JADX WARN: Code duplicated, block: B:74:0x019b  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01db  */
    /* JADX WARN: Code duplicated, block: B:98:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final v1 b(z zVar, j2 j2Var, Class cls, boolean z5) {
        boolean z11;
        Method methodP;
        j0 j0Var;
        String strZza;
        String[] strArrZzb;
        int length;
        ?? r11;
        List listSingletonList;
        ?? r13;
        j2 j2Var2;
        Class cls2;
        ?? r12;
        int modifiers;
        ?? r14;
        i0 i0Var;
        g0 g0VarB;
        g0 g0VarA;
        r1 r1Var;
        boolean z12;
        r1 r1Var2;
        Iterator it;
        String str;
        r1 r1Var3;
        String name;
        if (cls.isInterface()) {
            return v1.f29084b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        j2 j2Var3 = j2Var;
        Class cls3 = cls;
        while (true) {
            Type type = j2Var3.f28770b;
            if (cls3 == Object.class) {
                new ArrayList(linkedHashMap2.values());
                return new v1(linkedHashMap);
            }
            Field[] declaredFields = cls3.getDeclaredFields();
            if (cls3 != cls && declaredFields.length > 0) {
                t0.s(this.f29102e);
            }
            int length2 = declaredFields.length;
            boolean z13 = false;
            int i11 = 0;
            while (i11 < length2) {
                Field field = declaredFields[i11];
                boolean zD = this.d(field, true);
                boolean zD2 = this.d(field, z13);
                if (zD) {
                    if (z5) {
                        if (Modifier.isStatic(field.getModifiers())) {
                            z11 = z13;
                        } else {
                            methodP = f2.f28740a.p(cls3, field);
                            f2.d(methodP);
                            if (methodP.getAnnotation(j0.class) == null && field.getAnnotation(j0.class) == null) {
                                throw new zzck(df.f.l("@SerializedName on ", f2.c(methodP, z13), " is not supported"));
                            }
                            z11 = zD2;
                        }
                        if (methodP == null) {
                            f2.d(field);
                        }
                        Type typeK = t0.K(type, cls3, field.getGenericType(), new HashMap());
                        j0Var = (j0) field.getAnnotation(j0.class);
                        if (j0Var == null) {
                            switch (z.d.e(this.f29103f)) {
                                case 0:
                                    name = field.getName();
                                    break;
                                case 1:
                                    name = k2.a.R(field.getName());
                                    break;
                                case 2:
                                    name = k2.a.R(k2.a.Q(field.getName(), ' '));
                                    break;
                                case 3:
                                    name = k2.a.Q(field.getName(), '_').toUpperCase(Locale.ENGLISH);
                                    break;
                                case 4:
                                    name = k2.a.Q(field.getName(), '_').toLowerCase(Locale.ENGLISH);
                                    break;
                                case 5:
                                    name = k2.a.Q(field.getName(), '-').toLowerCase(Locale.ENGLISH);
                                    break;
                                case 6:
                                    name = k2.a.Q(field.getName(), '.').toLowerCase(Locale.ENGLISH);
                                    break;
                                default:
                                    throw null;
                            }
                            listSingletonList = Collections.singletonList(name);
                        } else {
                            strZza = j0Var.zza();
                            strArrZzb = j0Var.zzb();
                            length = strArrZzb.length;
                            if (length == 0) {
                                listSingletonList = Collections.singletonList(strZza);
                            } else {
                                ArrayList arrayList = new ArrayList(length + 1);
                                arrayList.add(strZza);
                                Collections.addAll(arrayList, strArrZzb);
                                r11 = 0;
                                r13 = arrayList;
                            }
                            String str2 = (String) r13.get(r11);
                            j2Var2 = new j2(typeK);
                            cls2 = j2Var2.f28769a;
                            if (cls2 == null && cls2.isPrimitive()) {
                                r12 = 1;
                            } else {
                                r12 = r11;
                            }
                            modifiers = field.getModifiers();
                            if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                                r14 = r11;
                            } else {
                                r14 = 1;
                            }
                            i0Var = (i0) field.getAnnotation(i0.class);
                            if (i0Var != null) {
                                g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                            } else {
                                g0VarB = null;
                            }
                            if (g0VarB == null) {
                                g0VarA = zVar.a(j2Var2);
                            } else {
                                g0VarA = g0VarB;
                            }
                            z12 = false;
                            r1Var = new r1(this, field, g0VarA, r12, r14);
                            if (z11) {
                                it = r13.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        break;
                                    }
                                    str = (String) it.next();
                                    r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                                    if (r1Var3 == null) {
                                        c(cls, str, r1Var3.f29042a, field);
                                        throw null;
                                    }
                                }
                            }
                            if (zD && (r1Var2 = (r1) linkedHashMap2.put(str2, r1Var)) != null) {
                                c(cls, str2, r1Var2.f29042a, field);
                                throw null;
                            }
                        }
                        r11 = z13;
                        r13 = listSingletonList;
                        String str3 = (String) r13.get(r11);
                        j2Var2 = new j2(typeK);
                        cls2 = j2Var2.f28769a;
                        if (cls2 == null) {
                            r12 = r11;
                        } else {
                            r12 = r11;
                        }
                        modifiers = field.getModifiers();
                        if (Modifier.isStatic(modifiers)) {
                            r14 = r11;
                        } else {
                            r14 = r11;
                        }
                        i0Var = (i0) field.getAnnotation(i0.class);
                        if (i0Var != null) {
                            g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                        } else {
                            g0VarB = null;
                        }
                        if (g0VarB == null) {
                            g0VarA = zVar.a(j2Var2);
                        } else {
                            g0VarA = g0VarB;
                        }
                        z12 = false;
                        r1Var = new r1(this, field, g0VarA, r12, r14);
                        if (z11) {
                            it = r13.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    break;
                                    break;
                                }
                                str = (String) it.next();
                                r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                                if (r1Var3 == null) {
                                    c(cls, str, r1Var3.f29042a, field);
                                    throw null;
                                }
                            }
                        }
                        if (zD) {
                            continue;
                        }
                    } else {
                        z11 = zD2;
                    }
                    methodP = null;
                    if (methodP == null) {
                        f2.d(field);
                    }
                    Type typeK2 = t0.K(type, cls3, field.getGenericType(), new HashMap());
                    j0Var = (j0) field.getAnnotation(j0.class);
                    if (j0Var == null) {
                        switch (z.d.e(this.f29103f)) {
                            case 0:
                                name = field.getName();
                                break;
                            case 1:
                                name = k2.a.R(field.getName());
                                break;
                            case 2:
                                name = k2.a.R(k2.a.Q(field.getName(), ' '));
                                break;
                            case 3:
                                name = k2.a.Q(field.getName(), '_').toUpperCase(Locale.ENGLISH);
                                break;
                            case 4:
                                name = k2.a.Q(field.getName(), '_').toLowerCase(Locale.ENGLISH);
                                break;
                            case 5:
                                name = k2.a.Q(field.getName(), '-').toLowerCase(Locale.ENGLISH);
                                break;
                            case 6:
                                name = k2.a.Q(field.getName(), '.').toLowerCase(Locale.ENGLISH);
                                break;
                            default:
                                throw null;
                        }
                        listSingletonList = Collections.singletonList(name);
                    } else {
                        strZza = j0Var.zza();
                        strArrZzb = j0Var.zzb();
                        length = strArrZzb.length;
                        if (length == 0) {
                            listSingletonList = Collections.singletonList(strZza);
                        } else {
                            ArrayList arrayList2 = new ArrayList(length + 1);
                            arrayList2.add(strZza);
                            Collections.addAll(arrayList2, strArrZzb);
                            r11 = 0;
                            r13 = arrayList2;
                        }
                        String str4 = (String) r13.get(r11);
                        j2Var2 = new j2(typeK2);
                        cls2 = j2Var2.f28769a;
                        if (cls2 == null) {
                            r12 = r11;
                        } else {
                            r12 = r11;
                        }
                        modifiers = field.getModifiers();
                        if (Modifier.isStatic(modifiers)) {
                            r14 = r11;
                        } else {
                            r14 = r11;
                        }
                        i0Var = (i0) field.getAnnotation(i0.class);
                        if (i0Var != null) {
                            g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                        } else {
                            g0VarB = null;
                        }
                        if (g0VarB == null) {
                            g0VarA = zVar.a(j2Var2);
                        } else {
                            g0VarA = g0VarB;
                        }
                        z12 = false;
                        r1Var = new r1(this, field, g0VarA, r12, r14);
                        if (z11) {
                            it = r13.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    break;
                                    break;
                                }
                                str = (String) it.next();
                                r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                                if (r1Var3 == null) {
                                    c(cls, str, r1Var3.f29042a, field);
                                    throw null;
                                }
                            }
                        }
                        if (zD) {
                            continue;
                        }
                    }
                    r11 = z13;
                    r13 = listSingletonList;
                    String str5 = (String) r13.get(r11);
                    j2Var2 = new j2(typeK2);
                    cls2 = j2Var2.f28769a;
                    if (cls2 == null) {
                        r12 = r11;
                    } else {
                        r12 = r11;
                    }
                    modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers)) {
                        r14 = r11;
                    } else {
                        r14 = r11;
                    }
                    i0Var = (i0) field.getAnnotation(i0.class);
                    if (i0Var != null) {
                        g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                    } else {
                        g0VarB = null;
                    }
                    if (g0VarB == null) {
                        g0VarA = zVar.a(j2Var2);
                    } else {
                        g0VarA = g0VarB;
                    }
                    z12 = false;
                    r1Var = new r1(this, field, g0VarA, r12, r14);
                    if (z11) {
                        it = r13.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                break;
                                break;
                            }
                            str = (String) it.next();
                            r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                            if (r1Var3 == null) {
                                c(cls, str, r1Var3.f29042a, field);
                                throw null;
                            }
                        }
                    }
                    if (zD) {
                        continue;
                    }
                } else if (zD2) {
                    zD2 = true;
                    if (z5) {
                        if (Modifier.isStatic(field.getModifiers())) {
                            z11 = z13;
                        } else {
                            methodP = f2.f28740a.p(cls3, field);
                            f2.d(methodP);
                            if (methodP.getAnnotation(j0.class) == null) {
                            }
                            z11 = zD2;
                        }
                        if (methodP == null) {
                            f2.d(field);
                        }
                        Type typeK3 = t0.K(type, cls3, field.getGenericType(), new HashMap());
                        j0Var = (j0) field.getAnnotation(j0.class);
                        if (j0Var == null) {
                            switch (z.d.e(this.f29103f)) {
                                case 0:
                                    name = field.getName();
                                    break;
                                case 1:
                                    name = k2.a.R(field.getName());
                                    break;
                                case 2:
                                    name = k2.a.R(k2.a.Q(field.getName(), ' '));
                                    break;
                                case 3:
                                    name = k2.a.Q(field.getName(), '_').toUpperCase(Locale.ENGLISH);
                                    break;
                                case 4:
                                    name = k2.a.Q(field.getName(), '_').toLowerCase(Locale.ENGLISH);
                                    break;
                                case 5:
                                    name = k2.a.Q(field.getName(), '-').toLowerCase(Locale.ENGLISH);
                                    break;
                                case 6:
                                    name = k2.a.Q(field.getName(), '.').toLowerCase(Locale.ENGLISH);
                                    break;
                                default:
                                    throw null;
                            }
                            listSingletonList = Collections.singletonList(name);
                        } else {
                            strZza = j0Var.zza();
                            strArrZzb = j0Var.zzb();
                            length = strArrZzb.length;
                            if (length == 0) {
                                listSingletonList = Collections.singletonList(strZza);
                            } else {
                                ArrayList arrayList3 = new ArrayList(length + 1);
                                arrayList3.add(strZza);
                                Collections.addAll(arrayList3, strArrZzb);
                                r11 = 0;
                                r13 = arrayList3;
                            }
                            String str6 = (String) r13.get(r11);
                            j2Var2 = new j2(typeK3);
                            cls2 = j2Var2.f28769a;
                            if (cls2 == null) {
                                r12 = r11;
                            } else {
                                r12 = r11;
                            }
                            modifiers = field.getModifiers();
                            if (Modifier.isStatic(modifiers)) {
                                r14 = r11;
                            } else {
                                r14 = r11;
                            }
                            i0Var = (i0) field.getAnnotation(i0.class);
                            if (i0Var != null) {
                                g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                            } else {
                                g0VarB = null;
                            }
                            if (g0VarB == null) {
                                g0VarA = zVar.a(j2Var2);
                            } else {
                                g0VarA = g0VarB;
                            }
                            z12 = false;
                            r1Var = new r1(this, field, g0VarA, r12, r14);
                            if (z11) {
                                it = r13.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        break;
                                        break;
                                    }
                                    str = (String) it.next();
                                    r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                                    if (r1Var3 == null) {
                                        c(cls, str, r1Var3.f29042a, field);
                                        throw null;
                                    }
                                }
                            }
                            if (zD) {
                                continue;
                            }
                        }
                        r11 = z13;
                        r13 = listSingletonList;
                        String str7 = (String) r13.get(r11);
                        j2Var2 = new j2(typeK3);
                        cls2 = j2Var2.f28769a;
                        if (cls2 == null) {
                            r12 = r11;
                        } else {
                            r12 = r11;
                        }
                        modifiers = field.getModifiers();
                        if (Modifier.isStatic(modifiers)) {
                            r14 = r11;
                        } else {
                            r14 = r11;
                        }
                        i0Var = (i0) field.getAnnotation(i0.class);
                        if (i0Var != null) {
                            g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                        } else {
                            g0VarB = null;
                        }
                        if (g0VarB == null) {
                            g0VarA = zVar.a(j2Var2);
                        } else {
                            g0VarA = g0VarB;
                        }
                        z12 = false;
                        r1Var = new r1(this, field, g0VarA, r12, r14);
                        if (z11) {
                            it = r13.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    break;
                                    break;
                                }
                                str = (String) it.next();
                                r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                                if (r1Var3 == null) {
                                    c(cls, str, r1Var3.f29042a, field);
                                    throw null;
                                }
                            }
                        }
                        if (zD) {
                            continue;
                        }
                    } else {
                        z11 = zD2;
                    }
                    methodP = null;
                    if (methodP == null) {
                        f2.d(field);
                    }
                    Type typeK4 = t0.K(type, cls3, field.getGenericType(), new HashMap());
                    j0Var = (j0) field.getAnnotation(j0.class);
                    if (j0Var == null) {
                        switch (z.d.e(this.f29103f)) {
                            case 0:
                                name = field.getName();
                                break;
                            case 1:
                                name = k2.a.R(field.getName());
                                break;
                            case 2:
                                name = k2.a.R(k2.a.Q(field.getName(), ' '));
                                break;
                            case 3:
                                name = k2.a.Q(field.getName(), '_').toUpperCase(Locale.ENGLISH);
                                break;
                            case 4:
                                name = k2.a.Q(field.getName(), '_').toLowerCase(Locale.ENGLISH);
                                break;
                            case 5:
                                name = k2.a.Q(field.getName(), '-').toLowerCase(Locale.ENGLISH);
                                break;
                            case 6:
                                name = k2.a.Q(field.getName(), '.').toLowerCase(Locale.ENGLISH);
                                break;
                            default:
                                throw null;
                        }
                        listSingletonList = Collections.singletonList(name);
                    } else {
                        strZza = j0Var.zza();
                        strArrZzb = j0Var.zzb();
                        length = strArrZzb.length;
                        if (length == 0) {
                            listSingletonList = Collections.singletonList(strZza);
                        } else {
                            ArrayList arrayList4 = new ArrayList(length + 1);
                            arrayList4.add(strZza);
                            Collections.addAll(arrayList4, strArrZzb);
                            r11 = 0;
                            r13 = arrayList4;
                        }
                        String str8 = (String) r13.get(r11);
                        j2Var2 = new j2(typeK4);
                        cls2 = j2Var2.f28769a;
                        if (cls2 == null) {
                            r12 = r11;
                        } else {
                            r12 = r11;
                        }
                        modifiers = field.getModifiers();
                        if (Modifier.isStatic(modifiers)) {
                            r14 = r11;
                        } else {
                            r14 = r11;
                        }
                        i0Var = (i0) field.getAnnotation(i0.class);
                        if (i0Var != null) {
                            g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                        } else {
                            g0VarB = null;
                        }
                        if (g0VarB == null) {
                            g0VarA = zVar.a(j2Var2);
                        } else {
                            g0VarA = g0VarB;
                        }
                        z12 = false;
                        r1Var = new r1(this, field, g0VarA, r12, r14);
                        if (z11) {
                            it = r13.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    break;
                                    break;
                                }
                                str = (String) it.next();
                                r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                                if (r1Var3 == null) {
                                    c(cls, str, r1Var3.f29042a, field);
                                    throw null;
                                }
                            }
                        }
                        if (zD) {
                            continue;
                        }
                    }
                    r11 = z13;
                    r13 = listSingletonList;
                    String str9 = (String) r13.get(r11);
                    j2Var2 = new j2(typeK4);
                    cls2 = j2Var2.f28769a;
                    if (cls2 == null) {
                        r12 = r11;
                    } else {
                        r12 = r11;
                    }
                    modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers)) {
                        r14 = r11;
                    } else {
                        r14 = r11;
                    }
                    i0Var = (i0) field.getAnnotation(i0.class);
                    if (i0Var != null) {
                        g0VarB = this.f29101d.b(this.f29099b, zVar, j2Var2, i0Var, false);
                    } else {
                        g0VarB = null;
                    }
                    if (g0VarB == null) {
                        g0VarA = zVar.a(j2Var2);
                    } else {
                        g0VarA = g0VarB;
                    }
                    z12 = false;
                    r1Var = new r1(this, field, g0VarA, r12, r14);
                    if (z11) {
                        it = r13.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                break;
                                break;
                            }
                            str = (String) it.next();
                            r1Var3 = (r1) linkedHashMap.put(str, r1Var);
                            if (r1Var3 == null) {
                                c(cls, str, r1Var3.f29042a, field);
                                throw null;
                            }
                        }
                    }
                    if (zD) {
                        continue;
                    }
                } else {
                    declaredFields = declaredFields;
                    z12 = z13;
                }
                i11++;
                this = this;
                z13 = z12;
                declaredFields = declaredFields;
            }
            j2 j2Var4 = new j2(t0.K(type, cls3, cls3.getGenericSuperclass(), new HashMap()));
            cls3 = j2Var4.f28769a;
            j2Var3 = j2Var4;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean d(Field field, boolean z5) {
        o0 o0Var = this.f29100c;
        o0Var.getClass();
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || o0Var.c(field.getType(), z5)) {
            return false;
        }
        List list = z5 ? o0Var.f28837b : o0Var.f28838c;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw df.f.f(it);
            }
        }
        return true;
    }
}
