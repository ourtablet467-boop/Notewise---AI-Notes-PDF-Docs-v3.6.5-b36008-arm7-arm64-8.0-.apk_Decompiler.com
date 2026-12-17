package oa;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.yygg.note.app.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f32315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f32316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f32317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f32318d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean a(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = v0.q0.f41885a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = v0.p0.f41880d;
            v0.p0 p0Var = (v0.p0) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (p0Var == null) {
                p0Var = new v0.p0();
                p0Var.f41881a = null;
                p0Var.f41882b = null;
                p0Var.f41883c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, p0Var);
            }
            WeakReference weakReference2 = p0Var.f41883c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                p0Var.f41883c = new WeakReference(keyEvent);
                if (p0Var.f41882b == null) {
                    p0Var.f41882b = new SparseArray();
                }
                SparseArray sparseArray = p0Var.f41882b;
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    throw new ClassCastException();
                }
            }
        }
        return false;
    }

    public static boolean b(v0.l lVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (lVar != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return lVar.superDispatchKeyEvent(keyEvent);
            }
            KeyEvent.DispatcherState keyDispatcherState = null;
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f32315a) {
                            try {
                                f32316b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f32315a = true;
                        }
                        Method method = f32316b;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (v0.q0.b(decorView, keyEvent)) {
                    return true;
                }
                if (decorView != null) {
                    keyDispatcherState = decorView.getKeyDispatcherState();
                }
                return keyEvent.dispatch(activity, keyDispatcherState, activity);
            }
            if (!(callback instanceof Dialog)) {
                if (view == null || !v0.q0.b(view, keyEvent)) {
                    if (lVar.superDispatchKeyEvent(keyEvent)) {
                    }
                }
                return true;
            }
            Dialog dialog = (Dialog) callback;
            if (!f32317c) {
                try {
                    Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                    f32318d = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused3) {
                }
                f32317c = true;
            }
            Field field = f32318d;
            if (field != null) {
                try {
                    onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                } catch (IllegalAccessException unused4) {
                    onKeyListener = null;
                }
            } else {
                onKeyListener = null;
            }
            if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            Window window2 = dialog.getWindow();
            if (window2.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView2 = window2.getDecorView();
            if (v0.q0.b(decorView2, keyEvent)) {
                return true;
            }
            if (decorView2 != null) {
                keyDispatcherState = decorView2.getKeyDispatcherState();
            }
            return keyEvent.dispatch(dialog, keyDispatcherState, dialog);
        }
        return zBooleanValue;
    }
}
