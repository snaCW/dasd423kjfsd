package rased.vpn.app.service.vpn;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class CustomNativeLoader2 {
    private static final String TAG = "CNL";

    private static String getNativeLibraryDir(Context context) {
        return context.getApplicationInfo().nativeLibraryDir;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean loadFromZip(android.content.Context r9, java.lang.String r10, java.io.File r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.service.vpn.CustomNativeLoader2.loadFromZip(android.content.Context, java.lang.String, java.io.File, java.lang.String):boolean");
    }

    public static File loadNativeBinary(Context context, String str, File file) {
        try {
            File file2 = new File(getNativeLibraryDir(context), str + ".so");
            if (file2.exists()) {
                if (file2.canExecute()) {
                    return file2;
                }
                setExecutable(file2);
                if (file2.canExecute()) {
                    return file2;
                }
            } else if (file.exists()) {
                if (file.canExecute()) {
                    return file;
                }
                setExecutable(file);
                if (file.canExecute()) {
                    return file;
                }
            }
            ArrayList arrayList = new ArrayList();
            String[] strArr = Build.SUPPORTED_ABIS;
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList.add(str2);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                String property = System.getProperty("os.arch");
                if (property != null && property.contains("686")) {
                    str3 = "x86";
                }
                if (loadFromZip(context, str, file, str3)) {
                    return file;
                }
            }
            return null;
        } catch (Throwable th) {
            Log.e(TAG, th.getMessage(), th);
            return null;
        }
    }

    private static void setExecutable(File file) {
        file.setReadable(true);
        file.setExecutable(true);
        file.setWritable(false);
        file.setWritable(true, true);
    }
}