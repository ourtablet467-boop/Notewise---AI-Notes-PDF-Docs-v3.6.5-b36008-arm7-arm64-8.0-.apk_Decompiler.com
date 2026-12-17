package j;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.p000firebaseauthapi.y8;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p.a3;
import p.g2;
import p.y2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends s1.f0 implements i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x f24278g;

    public h() {
        getSavedStateRegistry().c("androidx:appcompat", new g(this));
        addOnContextAvailableListener(new bn.m(this, 4));
    }

    @Override // e.q, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        x xVar = (x) m();
        xVar.z();
        ((ViewGroup) xVar.C.findViewById(R.id.content)).addView(view, layoutParams);
        xVar.f24352n.a(xVar.f24350m.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0266  */
    /* JADX WARN: Code duplicated, block: B:110:0x0285  */
    /* JADX WARN: Code duplicated, block: B:114:0x028f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0296  */
    /* JADX WARN: Code duplicated, block: B:134:0x0261 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:47:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:53:0x0130  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x015b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0173  */
    /* JADX WARN: Code duplicated, block: B:65:0x018b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x020a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0217  */
    /* JADX WARN: Code duplicated, block: B:89:0x0224  */
    /* JADX WARN: Code duplicated, block: B:90:0x0229  */
    /* JADX WARN: Code duplicated, block: B:95:0x0248  */
    /* JADX WARN: Code duplicated, block: B:97:0x0256  */
    /* JADX WARN: Code duplicated, block: B:98:0x025c  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        Configuration configuration3;
        n.c cVar;
        Resources.Theme theme;
        Method method;
        float f10;
        float f11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i51;
        int i52;
        int i53;
        int i54;
        x xVar = (x) m();
        xVar.f24355o0 = true;
        int i55 = xVar.f24362s0;
        if (i55 == -100) {
            i55 = m.f24310c;
        }
        int iF = xVar.F(context, i55);
        if (m.d(context)) {
            m.p(context);
        }
        r0.d dVarS = x.s(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(x.w(context, iF, dVarS, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof n.c) {
                    try {
                        ((n.c) context).a(x.w(context, iF, dVarS, null, false));
                    } catch (IllegalStateException unused2) {
                        if (x.J0) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            try {
                                if (configuration.equals(configuration2)) {
                                    configuration3 = null;
                                } else {
                                    configuration3 = new Configuration();
                                    configuration3.fontScale = 0.0f;
                                    if (configuration.diff(configuration2) != 0) {
                                        f10 = configuration.fontScale;
                                        f11 = configuration2.fontScale;
                                        if (f10 != f11) {
                                            configuration3.fontScale = f11;
                                        }
                                        i11 = configuration.mcc;
                                        i12 = configuration2.mcc;
                                        if (i11 != i12) {
                                            configuration3.mcc = i12;
                                        }
                                        i13 = configuration.mnc;
                                        i14 = configuration2.mnc;
                                        if (i13 != i14) {
                                            configuration3.mnc = i14;
                                        }
                                        r.a(configuration, configuration2, configuration3);
                                        i15 = configuration.touchscreen;
                                        i16 = configuration2.touchscreen;
                                        if (i15 != i16) {
                                            configuration3.touchscreen = i16;
                                        }
                                        i17 = configuration.keyboard;
                                        i18 = configuration2.keyboard;
                                        if (i17 != i18) {
                                            configuration3.keyboard = i18;
                                        }
                                        i19 = configuration.keyboardHidden;
                                        i21 = configuration2.keyboardHidden;
                                        if (i19 != i21) {
                                            configuration3.keyboardHidden = i21;
                                        }
                                        i22 = configuration.navigation;
                                        i23 = configuration2.navigation;
                                        if (i22 != i23) {
                                            configuration3.navigation = i23;
                                        }
                                        i24 = configuration.navigationHidden;
                                        i25 = configuration2.navigationHidden;
                                        if (i24 != i25) {
                                            configuration3.navigationHidden = i25;
                                        }
                                        i26 = configuration.orientation;
                                        i27 = configuration2.orientation;
                                        if (i26 != i27) {
                                            configuration3.orientation = i27;
                                        }
                                        i28 = configuration.screenLayout & 15;
                                        i29 = configuration2.screenLayout & 15;
                                        if (i28 != i29) {
                                            configuration3.screenLayout |= i29;
                                        }
                                        i31 = configuration.screenLayout & 192;
                                        i32 = configuration2.screenLayout & 192;
                                        if (i31 != i32) {
                                            configuration3.screenLayout |= i32;
                                        }
                                        i33 = configuration.screenLayout & 48;
                                        i34 = configuration2.screenLayout & 48;
                                        if (i33 != i34) {
                                            configuration3.screenLayout |= i34;
                                        }
                                        i35 = configuration.screenLayout & 768;
                                        i36 = configuration2.screenLayout & 768;
                                        if (i35 != i36) {
                                            configuration3.screenLayout |= i36;
                                        }
                                        i37 = configuration.colorMode & 3;
                                        i38 = configuration2.colorMode & 3;
                                        if (i37 != i38) {
                                            configuration3.colorMode |= i38;
                                        }
                                        i39 = configuration.colorMode & 12;
                                        i41 = configuration2.colorMode & 12;
                                        if (i39 != i41) {
                                            configuration3.colorMode |= i41;
                                        }
                                        i42 = configuration.uiMode & 15;
                                        i43 = configuration2.uiMode & 15;
                                        if (i42 != i43) {
                                            configuration3.uiMode |= i43;
                                        }
                                        i44 = configuration.uiMode & 48;
                                        i45 = configuration2.uiMode & 48;
                                        if (i44 != i45) {
                                            configuration3.uiMode |= i45;
                                        }
                                        i46 = configuration.screenWidthDp;
                                        i47 = configuration2.screenWidthDp;
                                        if (i46 != i47) {
                                            configuration3.screenWidthDp = i47;
                                        }
                                        i48 = configuration.screenHeightDp;
                                        i49 = configuration2.screenHeightDp;
                                        if (i48 != i49) {
                                            configuration3.screenHeightDp = i49;
                                        }
                                        i51 = configuration.smallestScreenWidthDp;
                                        i52 = configuration2.smallestScreenWidthDp;
                                        if (i51 != i52) {
                                            configuration3.smallestScreenWidthDp = i52;
                                        }
                                        i53 = configuration.densityDpi;
                                        i54 = configuration2.densityDpi;
                                        if (i53 != i54) {
                                            configuration3.densityDpi = i54;
                                        }
                                    }
                                    Configuration configurationW = x.w(context, iF, dVarS, configuration3, true);
                                    cVar = new n.c(context, com.yygg.note.app.R.style.Theme_AppCompat_Empty);
                                    cVar.a(configurationW);
                                    if (context.getTheme() != null) {
                                        theme = cVar.getTheme();
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            l0.j.a(theme);
                                        } else {
                                            synchronized (l0.b.f26860e) {
                                                if (!l0.b.f26862g) {
                                                    try {
                                                        Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                                        l0.b.f26861f = declaredMethod;
                                                        declaredMethod.setAccessible(true);
                                                    } catch (NoSuchMethodException unused3) {
                                                    }
                                                    l0.b.f26862g = true;
                                                }
                                                method = l0.b.f26861f;
                                                if (method != null) {
                                                    try {
                                                        method.invoke(theme, null);
                                                    } catch (IllegalAccessException | InvocationTargetException unused4) {
                                                        l0.b.f26861f = null;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    context = cVar;
                                }
                                if (context.getTheme() != null) {
                                    theme = cVar.getTheme();
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        l0.j.a(theme);
                                    } else {
                                        synchronized (l0.b.f26860e) {
                                            if (!l0.b.f26862g) {
                                                Method declaredMethod2 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                                l0.b.f26861f = declaredMethod2;
                                                declaredMethod2.setAccessible(true);
                                                l0.b.f26862g = true;
                                            }
                                            method = l0.b.f26861f;
                                            if (method != null) {
                                                method.invoke(theme, null);
                                            }
                                        }
                                    }
                                }
                            } catch (NullPointerException unused5) {
                            }
                            Configuration configurationW2 = x.w(context, iF, dVarS, configuration3, true);
                            cVar = new n.c(context, com.yygg.note.app.R.style.Theme_AppCompat_Empty);
                            cVar.a(configurationW2);
                            context = cVar;
                        }
                    }
                } else if (x.J0) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f10 = configuration.fontScale;
                            f11 = configuration2.fontScale;
                            if (f10 != f11) {
                                configuration3.fontScale = f11;
                            }
                            i11 = configuration.mcc;
                            i12 = configuration2.mcc;
                            if (i11 != i12) {
                                configuration3.mcc = i12;
                            }
                            i13 = configuration.mnc;
                            i14 = configuration2.mnc;
                            if (i13 != i14) {
                                configuration3.mnc = i14;
                            }
                            r.a(configuration, configuration2, configuration3);
                            i15 = configuration.touchscreen;
                            i16 = configuration2.touchscreen;
                            if (i15 != i16) {
                                configuration3.touchscreen = i16;
                            }
                            i17 = configuration.keyboard;
                            i18 = configuration2.keyboard;
                            if (i17 != i18) {
                                configuration3.keyboard = i18;
                            }
                            i19 = configuration.keyboardHidden;
                            i21 = configuration2.keyboardHidden;
                            if (i19 != i21) {
                                configuration3.keyboardHidden = i21;
                            }
                            i22 = configuration.navigation;
                            i23 = configuration2.navigation;
                            if (i22 != i23) {
                                configuration3.navigation = i23;
                            }
                            i24 = configuration.navigationHidden;
                            i25 = configuration2.navigationHidden;
                            if (i24 != i25) {
                                configuration3.navigationHidden = i25;
                            }
                            i26 = configuration.orientation;
                            i27 = configuration2.orientation;
                            if (i26 != i27) {
                                configuration3.orientation = i27;
                            }
                            i28 = configuration.screenLayout & 15;
                            i29 = configuration2.screenLayout & 15;
                            if (i28 != i29) {
                                configuration3.screenLayout |= i29;
                            }
                            i31 = configuration.screenLayout & 192;
                            i32 = configuration2.screenLayout & 192;
                            if (i31 != i32) {
                                configuration3.screenLayout |= i32;
                            }
                            i33 = configuration.screenLayout & 48;
                            i34 = configuration2.screenLayout & 48;
                            if (i33 != i34) {
                                configuration3.screenLayout |= i34;
                            }
                            i35 = configuration.screenLayout & 768;
                            i36 = configuration2.screenLayout & 768;
                            if (i35 != i36) {
                                configuration3.screenLayout |= i36;
                            }
                            i37 = configuration.colorMode & 3;
                            i38 = configuration2.colorMode & 3;
                            if (i37 != i38) {
                                configuration3.colorMode |= i38;
                            }
                            i39 = configuration.colorMode & 12;
                            i41 = configuration2.colorMode & 12;
                            if (i39 != i41) {
                                configuration3.colorMode |= i41;
                            }
                            i42 = configuration.uiMode & 15;
                            i43 = configuration2.uiMode & 15;
                            if (i42 != i43) {
                                configuration3.uiMode |= i43;
                            }
                            i44 = configuration.uiMode & 48;
                            i45 = configuration2.uiMode & 48;
                            if (i44 != i45) {
                                configuration3.uiMode |= i45;
                            }
                            i46 = configuration.screenWidthDp;
                            i47 = configuration2.screenWidthDp;
                            if (i46 != i47) {
                                configuration3.screenWidthDp = i47;
                            }
                            i48 = configuration.screenHeightDp;
                            i49 = configuration2.screenHeightDp;
                            if (i48 != i49) {
                                configuration3.screenHeightDp = i49;
                            }
                            i51 = configuration.smallestScreenWidthDp;
                            i52 = configuration2.smallestScreenWidthDp;
                            if (i51 != i52) {
                                configuration3.smallestScreenWidthDp = i52;
                            }
                            i53 = configuration.densityDpi;
                            i54 = configuration2.densityDpi;
                            if (i53 != i54) {
                                configuration3.densityDpi = i54;
                            }
                        }
                        Configuration configurationW3 = x.w(context, iF, dVarS, configuration3, true);
                        cVar = new n.c(context, com.yygg.note.app.R.style.Theme_AppCompat_Empty);
                        cVar.a(configurationW3);
                        if (context.getTheme() != null) {
                            theme = cVar.getTheme();
                            if (Build.VERSION.SDK_INT >= 29) {
                                l0.j.a(theme);
                            } else {
                                synchronized (l0.b.f26860e) {
                                    if (!l0.b.f26862g) {
                                        Method declaredMethod3 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                        l0.b.f26861f = declaredMethod3;
                                        declaredMethod3.setAccessible(true);
                                        l0.b.f26862g = true;
                                    }
                                    method = l0.b.f26861f;
                                    if (method != null) {
                                        method.invoke(theme, null);
                                    }
                                }
                            }
                        }
                        context = cVar;
                    } else {
                        configuration3 = null;
                    }
                    Configuration configurationW4 = x.w(context, iF, dVarS, configuration3, true);
                    cVar = new n.c(context, com.yygg.note.app.R.style.Theme_AppCompat_Empty);
                    cVar.a(configurationW4);
                    if (context.getTheme() != null) {
                        theme = cVar.getTheme();
                        if (Build.VERSION.SDK_INT >= 29) {
                            l0.j.a(theme);
                        } else {
                            synchronized (l0.b.f26860e) {
                                if (!l0.b.f26862g) {
                                    Method declaredMethod4 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    l0.b.f26861f = declaredMethod4;
                                    declaredMethod4.setAccessible(true);
                                    l0.b.f26862g = true;
                                }
                                method = l0.b.f26861f;
                                if (method != null) {
                                    method.invoke(theme, null);
                                }
                            }
                        }
                    }
                    context = cVar;
                }
            }
        } else if (context instanceof n.c) {
            ((n.c) context).a(x.w(context, iF, dVarS, null, false));
        } else if (x.J0) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f10 = configuration.fontScale;
                    f11 = configuration2.fontScale;
                    if (f10 != f11) {
                        configuration3.fontScale = f11;
                    }
                    i11 = configuration.mcc;
                    i12 = configuration2.mcc;
                    if (i11 != i12) {
                        configuration3.mcc = i12;
                    }
                    i13 = configuration.mnc;
                    i14 = configuration2.mnc;
                    if (i13 != i14) {
                        configuration3.mnc = i14;
                    }
                    r.a(configuration, configuration2, configuration3);
                    i15 = configuration.touchscreen;
                    i16 = configuration2.touchscreen;
                    if (i15 != i16) {
                        configuration3.touchscreen = i16;
                    }
                    i17 = configuration.keyboard;
                    i18 = configuration2.keyboard;
                    if (i17 != i18) {
                        configuration3.keyboard = i18;
                    }
                    i19 = configuration.keyboardHidden;
                    i21 = configuration2.keyboardHidden;
                    if (i19 != i21) {
                        configuration3.keyboardHidden = i21;
                    }
                    i22 = configuration.navigation;
                    i23 = configuration2.navigation;
                    if (i22 != i23) {
                        configuration3.navigation = i23;
                    }
                    i24 = configuration.navigationHidden;
                    i25 = configuration2.navigationHidden;
                    if (i24 != i25) {
                        configuration3.navigationHidden = i25;
                    }
                    i26 = configuration.orientation;
                    i27 = configuration2.orientation;
                    if (i26 != i27) {
                        configuration3.orientation = i27;
                    }
                    i28 = configuration.screenLayout & 15;
                    i29 = configuration2.screenLayout & 15;
                    if (i28 != i29) {
                        configuration3.screenLayout |= i29;
                    }
                    i31 = configuration.screenLayout & 192;
                    i32 = configuration2.screenLayout & 192;
                    if (i31 != i32) {
                        configuration3.screenLayout |= i32;
                    }
                    i33 = configuration.screenLayout & 48;
                    i34 = configuration2.screenLayout & 48;
                    if (i33 != i34) {
                        configuration3.screenLayout |= i34;
                    }
                    i35 = configuration.screenLayout & 768;
                    i36 = configuration2.screenLayout & 768;
                    if (i35 != i36) {
                        configuration3.screenLayout |= i36;
                    }
                    i37 = configuration.colorMode & 3;
                    i38 = configuration2.colorMode & 3;
                    if (i37 != i38) {
                        configuration3.colorMode |= i38;
                    }
                    i39 = configuration.colorMode & 12;
                    i41 = configuration2.colorMode & 12;
                    if (i39 != i41) {
                        configuration3.colorMode |= i41;
                    }
                    i42 = configuration.uiMode & 15;
                    i43 = configuration2.uiMode & 15;
                    if (i42 != i43) {
                        configuration3.uiMode |= i43;
                    }
                    i44 = configuration.uiMode & 48;
                    i45 = configuration2.uiMode & 48;
                    if (i44 != i45) {
                        configuration3.uiMode |= i45;
                    }
                    i46 = configuration.screenWidthDp;
                    i47 = configuration2.screenWidthDp;
                    if (i46 != i47) {
                        configuration3.screenWidthDp = i47;
                    }
                    i48 = configuration.screenHeightDp;
                    i49 = configuration2.screenHeightDp;
                    if (i48 != i49) {
                        configuration3.screenHeightDp = i49;
                    }
                    i51 = configuration.smallestScreenWidthDp;
                    i52 = configuration2.smallestScreenWidthDp;
                    if (i51 != i52) {
                        configuration3.smallestScreenWidthDp = i52;
                    }
                    i53 = configuration.densityDpi;
                    i54 = configuration2.densityDpi;
                    if (i53 != i54) {
                        configuration3.densityDpi = i54;
                    }
                }
                Configuration configurationW5 = x.w(context, iF, dVarS, configuration3, true);
                cVar = new n.c(context, com.yygg.note.app.R.style.Theme_AppCompat_Empty);
                cVar.a(configurationW5);
                if (context.getTheme() != null) {
                    theme = cVar.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        l0.j.a(theme);
                    } else {
                        synchronized (l0.b.f26860e) {
                            if (!l0.b.f26862g) {
                                Method declaredMethod5 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                l0.b.f26861f = declaredMethod5;
                                declaredMethod5.setAccessible(true);
                                l0.b.f26862g = true;
                            }
                            method = l0.b.f26861f;
                            if (method != null) {
                                method.invoke(theme, null);
                            }
                        }
                    }
                }
                context = cVar;
            } else {
                configuration3 = null;
            }
            Configuration configurationW6 = x.w(context, iF, dVarS, configuration3, true);
            cVar = new n.c(context, com.yygg.note.app.R.style.Theme_AppCompat_Empty);
            cVar.a(configurationW6);
            if (context.getTheme() != null) {
                theme = cVar.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    l0.j.a(theme);
                } else {
                    synchronized (l0.b.f26860e) {
                        if (!l0.b.f26862g) {
                            Method declaredMethod6 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            l0.b.f26861f = declaredMethod6;
                            declaredMethod6.setAccessible(true);
                            l0.b.f26862g = true;
                        }
                        method = l0.b.f26861f;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    }
                }
            }
            context = cVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        ((x) m()).D();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // i0.h, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((x) m()).D();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i11) {
        x xVar = (x) m();
        xVar.z();
        return xVar.f24350m.findViewById(i11);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        x xVar = (x) m();
        if (xVar.f24358q == null) {
            xVar.D();
            h0 h0Var = xVar.f24356p;
            xVar.f24358q = new n.h(h0Var != null ? h0Var.b() : xVar.f24348l);
        }
        return xVar.f24358q;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i11 = a3.f33752a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        x xVar = (x) m();
        if (xVar.f24356p != null) {
            xVar.D();
            xVar.f24356p.getClass();
            xVar.E(0);
        }
    }

    public final m m() {
        if (this.f24278g == null) {
            l lVar = m.f24309b;
            this.f24278g = new x(this, null, this, this);
        }
        return this.f24278g;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // e.q, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        x xVar = (x) m();
        if (xVar.H && xVar.B) {
            xVar.D();
            h0 h0Var = xVar.f24356p;
            if (h0Var != null) {
                h0Var.e(h0Var.f24281a.getResources().getBoolean(com.yygg.note.app.R.bool.abc_action_bar_embed_tabs));
            }
        }
        p.s sVarA = p.s.a();
        Context context = xVar.f24348l;
        synchronized (sVarA) {
            g2 g2Var = sVarA.f33960a;
            synchronized (g2Var) {
                try {
                    w.h hVar = (w.h) g2Var.f33802b.get(context);
                    if (hVar != null) {
                        hVar.a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        xVar.f24360r0 = new Configuration(xVar.f24348l.getResources().getConfiguration());
        xVar.q(false, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // s1.f0, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m().f();
    }

    @Override // s1.f0, e.q, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        Intent intentB;
        if (!super.onMenuItemSelected(i11, menuItem)) {
            x xVar = (x) m();
            xVar.D();
            h0 h0Var = xVar.f24356p;
            if (menuItem.getItemId() != 16908332 || h0Var == null || (((y2) h0Var.f24285e).f34013b & 4) == 0 || (intentB = i0.e.b(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(intentB)) {
                navigateUpTo(intentB);
                return true;
            }
            y8 y8Var = new y8(this);
            Intent intentB2 = i0.e.b(this);
            if (intentB2 == null) {
                intentB2 = i0.e.b(this);
            }
            if (intentB2 != null) {
                ComponentName component = intentB2.getComponent();
                if (component == null) {
                    component = intentB2.resolveActivity(((Context) y8Var.f5858d).getPackageManager());
                }
                y8Var.a(component);
                ((ArrayList) y8Var.f5857c).add(intentB2);
            }
            y8Var.b();
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((x) m()).z();
    }

    @Override // s1.f0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        x xVar = (x) m();
        xVar.D();
        h0 h0Var = xVar.f24356p;
        if (h0Var != null) {
            h0Var.f24299t = true;
        }
    }

    @Override // s1.f0, android.app.Activity
    public final void onStart() {
        super.onStart();
        ((x) m()).q(true, false);
    }

    @Override // s1.f0, android.app.Activity
    public final void onStop() {
        super.onStop();
        x xVar = (x) m();
        xVar.D();
        h0 h0Var = xVar.f24356p;
        if (h0Var != null) {
            h0Var.f24299t = false;
            kh.e eVar = h0Var.f24298s;
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i11) {
        super.onTitleChanged(charSequence, i11);
        m().o(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        ((x) m()).D();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    @Override // e.q, android.app.Activity
    public final void setContentView(int i11) {
        initializeViewTreeOwners();
        m().j(i11);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i11) {
        super.setTheme(i11);
        ((x) m()).f24364t0 = i11;
    }

    @Override // e.q, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        m().k(view);
    }

    @Override // e.q, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        m().l(view, layoutParams);
    }
}
