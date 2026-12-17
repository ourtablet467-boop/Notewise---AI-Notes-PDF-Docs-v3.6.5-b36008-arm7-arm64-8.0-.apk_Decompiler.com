package di;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Intent {
    public b(Intent intent) {
        super(intent == null ? new Intent() : intent);
    }

    public final String a() {
        try {
            String action = super.getAction();
            return action == null ? "" : action;
        } catch (Throwable unused) {
            return "";
        }
    }

    public final boolean c() {
        boolean z5;
        try {
            super.getStringExtra("ANYTHING");
            z5 = false;
        } catch (Throwable unused) {
            z5 = true;
        }
        if (z5) {
            Pattern pattern = yh.a.f46394a;
            if (!TextUtils.isEmpty("hasIntentBomb")) {
                yh.a.b("hasIntentBomb", false);
            }
        }
        return z5;
    }

    @Override // android.content.Intent
    public final String getAction() {
        try {
            return super.getAction();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // android.content.Intent
    public final boolean[] getBooleanArrayExtra(String str) {
        try {
            return super.getBooleanArrayExtra(str);
        } catch (Throwable unused) {
            return new boolean[0];
        }
    }

    @Override // android.content.Intent
    public final boolean getBooleanExtra(String str, boolean z5) {
        try {
            return super.getBooleanExtra(str, z5);
        } catch (Throwable unused) {
            return z5;
        }
    }

    @Override // android.content.Intent
    public final Bundle getBundleExtra(String str) {
        try {
            return super.getBundleExtra(str);
        } catch (Throwable unused) {
            return new Bundle();
        }
    }

    @Override // android.content.Intent
    public final byte[] getByteArrayExtra(String str) {
        try {
            return super.getByteArrayExtra(str);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override // android.content.Intent
    public final byte getByteExtra(String str, byte b11) {
        try {
            return super.getByteExtra(str, b11);
        } catch (Throwable unused) {
            return b11;
        }
    }

    @Override // android.content.Intent
    public final char[] getCharArrayExtra(String str) {
        try {
            return super.getCharArrayExtra(str);
        } catch (Throwable unused) {
            return new char[0];
        }
    }

    @Override // android.content.Intent
    public final char getCharExtra(String str, char c8) {
        try {
            return super.getCharExtra(str, c8);
        } catch (Throwable unused) {
            return c8;
        }
    }

    @Override // android.content.Intent
    public final CharSequence[] getCharSequenceArrayExtra(String str) {
        try {
            return super.getCharSequenceArrayExtra(str);
        } catch (Throwable unused) {
            return new CharSequence[0];
        }
    }

    @Override // android.content.Intent
    public final ArrayList getCharSequenceArrayListExtra(String str) {
        try {
            return super.getCharSequenceArrayListExtra(str);
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    @Override // android.content.Intent
    public final CharSequence getCharSequenceExtra(String str) {
        try {
            return super.getCharSequenceExtra(str);
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // android.content.Intent
    public final Uri getData() {
        try {
            return super.getData();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.Intent
    public final double[] getDoubleArrayExtra(String str) {
        try {
            return super.getDoubleArrayExtra(str);
        } catch (Throwable unused) {
            return new double[0];
        }
    }

    @Override // android.content.Intent
    public final double getDoubleExtra(String str, double d11) {
        try {
            return super.getDoubleExtra(str, d11);
        } catch (Throwable unused) {
            return d11;
        }
    }

    @Override // android.content.Intent
    public final Bundle getExtras() {
        try {
            return super.getExtras();
        } catch (Throwable unused) {
            return new Bundle();
        }
    }

    @Override // android.content.Intent
    public final float[] getFloatArrayExtra(String str) {
        try {
            return super.getFloatArrayExtra(str);
        } catch (Throwable unused) {
            return new float[0];
        }
    }

    @Override // android.content.Intent
    public final float getFloatExtra(String str, float f10) {
        try {
            return super.getFloatExtra(str, f10);
        } catch (Throwable unused) {
            return f10;
        }
    }

    @Override // android.content.Intent
    public final int[] getIntArrayExtra(String str) {
        try {
            return super.getIntArrayExtra(str);
        } catch (Throwable unused) {
            return new int[0];
        }
    }

    @Override // android.content.Intent
    public final int getIntExtra(String str, int i11) {
        try {
            return super.getIntExtra(str, i11);
        } catch (Throwable unused) {
            return i11;
        }
    }

    @Override // android.content.Intent
    public final ArrayList getIntegerArrayListExtra(String str) {
        try {
            return super.getIntegerArrayListExtra(str);
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    @Override // android.content.Intent
    public final long[] getLongArrayExtra(String str) {
        try {
            return super.getLongArrayExtra(str);
        } catch (Throwable unused) {
            return new long[0];
        }
    }

    @Override // android.content.Intent
    public final long getLongExtra(String str, long j11) {
        try {
            return super.getLongExtra(str, j11);
        } catch (Throwable unused) {
            return j11;
        }
    }

    @Override // android.content.Intent
    public final Parcelable[] getParcelableArrayExtra(String str) {
        try {
            return super.getParcelableArrayExtra(str);
        } catch (Throwable unused) {
            return new Parcelable[0];
        }
    }

    @Override // android.content.Intent
    public final ArrayList getParcelableArrayListExtra(String str) {
        try {
            return super.getParcelableArrayListExtra(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.Intent
    public final Parcelable getParcelableExtra(String str) {
        try {
            return super.getParcelableExtra(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.Intent
    public final String getScheme() {
        try {
            return super.getScheme();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.Intent
    public final Serializable getSerializableExtra(String str) {
        try {
            return super.getSerializableExtra(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.Intent
    public final short[] getShortArrayExtra(String str) {
        try {
            return super.getShortArrayExtra(str);
        } catch (Throwable unused) {
            return new short[0];
        }
    }

    @Override // android.content.Intent
    public final short getShortExtra(String str, short s4) {
        try {
            return super.getShortExtra(str, s4);
        } catch (Throwable unused) {
            return s4;
        }
    }

    @Override // android.content.Intent
    public final String[] getStringArrayExtra(String str) {
        try {
            return super.getStringArrayExtra(str);
        } catch (Throwable unused) {
            return new String[0];
        }
    }

    @Override // android.content.Intent
    public final ArrayList getStringArrayListExtra(String str) {
        try {
            return super.getStringArrayListExtra(str);
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    @Override // android.content.Intent
    public final String getStringExtra(String str) {
        try {
            return super.getStringExtra(str);
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // android.content.Intent
    public final boolean hasExtra(String str) {
        try {
            return super.hasExtra(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, Parcelable parcelable) {
        try {
            return super.putExtra(str, parcelable);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtras(Intent intent) {
        try {
            return super.putExtras(intent);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putParcelableArrayListExtra(String str, ArrayList arrayList) {
        try {
            return super.putParcelableArrayListExtra(str, arrayList);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final void removeExtra(String str) {
        try {
            super.removeExtra(str);
        } catch (Throwable th2) {
            yh.a.a("removeExtra: " + th2.getMessage());
        }
    }

    @Override // android.content.Intent
    public final Intent setAction(String str) {
        try {
            return super.setAction(str);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent setPackage(String str) {
        try {
            return super.setPackage(str);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final void setSelector(Intent intent) {
        try {
            super.setSelector(intent);
        } catch (Throwable th2) {
            yh.a.a("setSelector: " + th2.getMessage());
        }
    }

    @Override // android.content.Intent
    public final String toURI() {
        try {
            return super.toURI();
        } catch (Throwable th2) {
            yh.a.a("toURI: exception " + th2.getMessage());
            return "";
        }
    }

    @Override // android.content.Intent
    public final String toUri(int i11) {
        try {
            return super.toUri(i11);
        } catch (Throwable th2) {
            yh.a.a("toUri: " + th2.getMessage());
            return "";
        }
    }

    @Override // android.content.Intent
    public final Serializable getSerializableExtra(String str, Class cls) {
        try {
            Serializable serializableExtra = super.getSerializableExtra(str);
            if (cls.isInstance(serializableExtra)) {
                return (Serializable) cls.cast(serializableExtra);
            }
        } catch (Throwable th2) {
            yh.a.a("getSerializable exception: " + th2.getMessage());
        }
        return null;
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, Parcelable[] parcelableArr) {
        try {
            return super.putExtra(str, parcelableArr);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, Serializable serializable) {
        try {
            return super.putExtra(str, serializable);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, int i11) {
        try {
            return super.putExtra(str, i11);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, String str2) {
        try {
            return super.putExtra(str, str2);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, String[] strArr) {
        try {
            return super.putExtra(str, strArr);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, CharSequence charSequence) {
        try {
            return super.putExtra(str, charSequence);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, CharSequence[] charSequenceArr) {
        try {
            return super.putExtra(str, charSequenceArr);
        } catch (Throwable unused) {
            return this;
        }
    }

    @Override // android.content.Intent
    public final Intent putExtra(String str, Bundle bundle) {
        try {
            return super.putExtra(str, bundle);
        } catch (Throwable unused) {
            return this;
        }
    }
}
