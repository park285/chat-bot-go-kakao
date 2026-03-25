package pA;

import android.net.Uri;
import android.os.Environment;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Formatter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CookieFileUtils.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public class b {
    public static final pA.a a = new pA.a();
    public static final String b = b.class.getSimpleName();

    /* JADX INFO: compiled from: CookieFileUtils.java */
    public enum a {
        KakaoForPrivate(1),
        ChattingPlus(2),
        KakaoLink(3);

        private final int type;

        a(int i) {
            this.type = i;
        }

        public int getType() {
            return this.type;
        }
    }

    public static JSONObject a(Uri uri, a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uri", uri.toString());
            jSONObject.put("type", aVar.getType());
            return jSONObject;
        } catch (JSONException e) {
            e.toString();
            return jSONObject;
        }
    }

    public static File b() {
        File file = e() ? new File(c(), "KakaoTalk/cookie") : new File(Environment.getExternalStorageDirectory(), "KakaoTalk/cookie");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File c() {
        File file = new File(Environment.getExternalStorageDirectory(), "Android/data/com.kakao.talk");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static String d(String str, boolean z) {
        Formatter formatter = new Formatter();
        if (z) {
            str = "s_" + str;
        }
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
                for (byte b2 : messageDigest.digest()) {
                    formatter.format("%02x", Byte.valueOf(b2));
                }
                String str2 = "." + formatter.toString();
                formatter.close();
                return str2;
            } catch (Exception e) {
                e.toString();
                formatter.close();
                return null;
            }
        } catch (Throwable th) {
            formatter.close();
            throw th;
        }
    }

    public static boolean e() {
        return !Environment.isExternalStorageLegacy();
    }

    public static void f(String str, Uri uri, a aVar) throws Throwable {
        g(str, a(uri, aVar));
    }

    public static void g(String str, JSONObject jSONObject) throws Throwable {
        h(str, jSONObject, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h(java.lang.String r5, org.json.JSONObject r6, boolean r7) throws java.lang.Throwable {
        /*
            if (r5 != 0) goto L3
            return
        L3:
            java.io.File r0 = b()
            java.lang.String r5 = d(r5, r7)
            boolean r1 = Sz0.t.r(r5)
            if (r1 == 0) goto L12
            goto L61
        L12:
            java.io.File r1 = new java.io.File
            r1.<init>(r0, r5)
            r5 = 0
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L56
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L56
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            if (r7 == 0) goto L33
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r3 = 2419200000(0x90321000, double:1.1952436104E-314)
            long r1 = r1 + r3
            goto L37
        L2f:
            r5 = move-exception
            goto L62
        L31:
            r5 = move-exception
            goto L59
        L33:
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
        L37:
            java.lang.String r7 = "time"
            r5.put(r7, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            java.lang.String r7 = "data"
            r5.put(r7, r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            pA.a r6 = pA.b.a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            java.lang.String r5 = r6.a(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            Mz0.s.C(r5, r0)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r0.close()     // Catch: java.lang.Exception -> L61
            return
        L52:
            r6 = move-exception
            r0 = r5
            r5 = r6
            goto L62
        L56:
            r6 = move-exception
            r0 = r5
            r5 = r6
        L59:
            r5.toString()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L61
            r0.close()     // Catch: java.lang.Exception -> L61
        L61:
            return
        L62:
            if (r0 == 0) goto L67
            r0.close()     // Catch: java.lang.Exception -> L67
        L67:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: pA.b.h(java.lang.String, org.json.JSONObject, boolean):void");
    }
}
