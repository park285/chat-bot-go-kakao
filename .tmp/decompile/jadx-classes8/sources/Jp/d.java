package Jp;

import a_vcard.android.syncml.pim.vcard.VCardException;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcelable;
import android.provider.ContactsContract;
import com.kakao.talk.application.App;
import com.kakao.talk.contact.ContactProviderException;
import com.kakao.talk.core.exception.NonCrashLogException;
import e.a;
import iy0.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import ry0.C1064B;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: VCardUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u000bJ\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LJp/d;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "Ljava/io/File;", "j", "(Landroid/net/Uri;)Ljava/io/File;", "", "h", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "Le/a;", "g", "(Landroid/net/Uri;Landroid/content/Context;)Ljava/util/List;", "k", "vcardString", "Landroid/content/Intent;", "b", "(Ljava/lang/String;)Landroid/content/Intent;", "e", "(Landroid/net/Uri;)Le/a;", "f", "Landroid/database/Cursor;", "cursor", "i", "(Landroid/content/Context;Landroid/database/Cursor;)Le/a;", "c", "(Ljava/lang/String;)Le/a;", "d", "(Ljava/lang/String;)Ljava/util/List;", "a", "(Ljava/lang/String;)Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    public static final d a = new d();

    @JvmStatic
    public static final List<e.a> g(Uri uri, Context context) {
        BufferedReader bufferedReader;
        Intrinsics.j(uri, "uri");
        Intrinsics.j(context, "context");
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        Uri uri2 = Uri.parse(s.S(string, "lookup", "as_vcard", false, 4, (Object) null));
        List<e.a> arrayList = new ArrayList<>();
        StringBuffer stringBuffer = new StringBuffer();
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri2);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, "UTF-8"));
            } finally {
            }
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                    stringBuffer.append("\n");
                } finally {
                }
            }
            d dVar = a;
            String string2 = stringBuffer.toString();
            Intrinsics.i(string2, "toString(...)");
            arrayList = dVar.d(string2);
            Unit unit = Unit.a;
            CloseableKt.a(bufferedReader, (Throwable) null);
            CloseableKt.a(inputStreamOpenInputStream, (Throwable) null);
        } catch (Exception unused) {
        }
        return arrayList;
    }

    @JvmStatic
    public static final String h(Uri uri) {
        e.a aVarE;
        if (uri == null || (aVarE = a.e(uri)) == null) {
            return null;
        }
        return aVarE.a;
    }

    @JvmStatic
    public static final File j(Uri uri) throws ContactProviderException {
        String strK = a.k(uri);
        if (strK == null) {
            return null;
        }
        File fileI = C1064B.a.I("vcard");
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileI), "UTF-8");
            try {
                outputStreamWriter.write(strK);
                Unit unit = Unit.a;
                CloseableKt.a(outputStreamWriter, (Throwable) null);
                return fileI;
            } finally {
            }
        } catch (FileNotFoundException e) {
            throw new ContactProviderException("file not found", e);
        } catch (UnsupportedEncodingException e2) {
            throw new ContactProviderException("unsupported encoding is used", e2);
        } catch (IOException e3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format(Locale.US, "exception during writing  vcardString(%s)", Arrays.copyOf(new Object[]{strK}, 1));
            Intrinsics.i(str, "format(...)");
            throw new ContactProviderException(str, e3);
        }
    }

    public final String a(String vcardString) {
        if (StringsKt__StringsKt.z0(vcardString)) {
            return vcardString;
        }
        String[] strArr = (String[]) new Regex("\\r?\\n").o(vcardString, 0).toArray(new String[0]);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < strArr.length) {
            try {
                String str = strArr[i];
                sb.append(str);
                if (s.Y(str, "N;", false, 2, (Object) null) || s.Y(str, "FN;", false, 2, (Object) null)) {
                    if (s.I(str, "=", false, 2, (Object) null)) {
                        while (i < strArr.length - 1) {
                            int i2 = i + 1;
                            String str2 = strArr[i2];
                            if (!s.Y(str2, "=", false, 2, (Object) null)) {
                                break;
                            }
                            String strSubstring = str2.substring(1);
                            Intrinsics.i(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            i = i2;
                        }
                    }
                }
                sb.append("\n");
                i++;
            } catch (Exception e) {
                InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("Failed to convertVCardStringToWorkaroundBug " + vcardString, e), null, 2, null);
            }
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final Intent b(String vcardString) throws ContactProviderException {
        Intrinsics.j(vcardString, "vcardString");
        e.a aVarC = c(vcardString);
        if (aVarC == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        List<a.c> list = aVarC.g;
        if (list != null) {
            for (a.c cVar : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                int i = cVar.a;
                if (i == 0) {
                    i = 7;
                }
                contentValues.put("data2", Integer.valueOf(i));
                contentValues.put("data1", cVar.b);
                arrayList.add(contentValues);
            }
        }
        List<a.a> list2 = aVarC.h;
        if (list2 != null) {
            for (a.a aVar : list2) {
                ContentValues contentValues2 = new ContentValues();
                int i2 = aVar.a;
                if (i2 == 1) {
                    contentValues2.put("mimetype", "vnd.android.cursor.item/email_v2");
                    int i3 = aVar.b;
                    contentValues2.put("data2", Integer.valueOf(i3 != 0 ? i3 : 3));
                    contentValues2.put("data1", aVar.c);
                } else if (i2 == 2) {
                    contentValues2.put("mimetype", "vnd.android.cursor.item/postal-address_v2");
                    int i4 = aVar.b;
                    contentValues2.put("data2", Integer.valueOf(i4 != 0 ? i4 : 3));
                    contentValues2.put("data1", aVar.c);
                }
                arrayList.add(contentValues2);
            }
        }
        Intent intent = new Intent("android.intent.action.INSERT", ContactsContract.Contacts.CONTENT_URI);
        intent.putExtra("name", aVarC.a);
        intent.putParcelableArrayListExtra("data", arrayList);
        intent.setFlags(1);
        return intent;
    }

    public final e.a c(String vcardString) throws ContactProviderException {
        e.d dVar = new e.d();
        d.c cVar = new d.c();
        String strA = a(vcardString);
        try {
            if (dVar.c(strA, "UTF-8", cVar)) {
                List list = cVar.a;
                if (list.size() != 0) {
                    return e.a.e((d.d) list.get(0), 0);
                }
                throw new ContactProviderException("pimContacts size is zero");
            }
            throw new ContactProviderException("failed to parse vCard file : " + strA);
        } catch (IOException e) {
            throw new ContactProviderException("failed to parse vCard file : " + strA, e);
        } catch (VCardException e2) {
            throw new ContactProviderException("failed to parse vCard file : " + strA, e2);
        }
    }

    public final List<e.a> d(String vcardString) throws ContactProviderException {
        e.d dVar = new e.d();
        d.c cVar = new d.c();
        String strA = a(vcardString);
        try {
            if (!dVar.c(strA, "UTF-8", cVar)) {
                throw new ContactProviderException("failed to parse vCard file : " + strA);
            }
            List list = cVar.a;
            if (list.size() == 0) {
                throw new ContactProviderException("pimContacts size is zero");
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                e.a aVarE = e.a.e((d.d) it.next(), 0);
                Intrinsics.i(aVarE, "constructContactFromVNode(...)");
                arrayList.add(aVarE);
            }
            return arrayList;
        } catch (Exception e) {
            throw new ContactProviderException("failed to parse vCard file : " + strA, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final e.a e(android.net.Uri r11) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Jp.d.e(android.net.Uri):e.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final e.a f(android.net.Uri r9) {
        /*
            r8 = this;
            r8 = 0
            com.kakao.talk.application.App$a r0 = com.kakao.talk.application.App.I     // Catch: java.lang.Exception -> L78
            com.kakao.talk.application.App r1 = r0.a()     // Catch: java.lang.Exception -> L78
            android.content.ContentResolver r2 = r1.getContentResolver()     // Catch: java.lang.Exception -> L78
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r3 = r9
            android.database.Cursor r9 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L74
            if (r9 == 0) goto L73
            boolean r1 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L5c
            java.lang.String r1 = "is_user_profile"
            int r1 = r9.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = ""
            if (r1 < 0) goto L33
            java.lang.String r1 = r9.getString(r1)     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L2d
            goto L33
        L2d:
            r2 = r1
            goto L33
        L2f:
            r0 = move-exception
            r2 = r8
        L31:
            r1 = r0
            goto L69
        L33:
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L2f
            if (r1 <= 0) goto L5c
            java.lang.String r1 = "1"
            boolean r1 = kotlin.jvm.internal.Intrinsics.e(r1, r2)     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L50
            com.kakao.talk.application.App r0 = r0.a()     // Catch: java.lang.Throwable -> L2f
            java.util.List r0 = g(r3, r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L2f
            e.a r0 = (e.a) r0     // Catch: java.lang.Throwable -> L2f
            goto L5a
        L50:
            Jp.d r1 = Jp.d.a     // Catch: java.lang.Throwable -> L2f
            com.kakao.talk.application.App r0 = r0.a()     // Catch: java.lang.Throwable -> L2f
            e.a r0 = r1.i(r0, r9)     // Catch: java.lang.Throwable -> L2f
        L5a:
            r1 = r0
            goto L5d
        L5c:
            r1 = r8
        L5d:
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L66
            kotlin.io.CloseableKt.a(r9, r8)     // Catch: java.lang.Exception -> L63
            return r1
        L63:
            r0 = move-exception
            r9 = r0
            goto L7b
        L66:
            r0 = move-exception
            r2 = r1
            goto L31
        L69:
            throw r1     // Catch: java.lang.Throwable -> L6a
        L6a:
            r0 = move-exception
            kotlin.io.CloseableKt.a(r9, r1)     // Catch: java.lang.Exception -> L6f
            throw r0     // Catch: java.lang.Exception -> L6f
        L6f:
            r0 = move-exception
            r9 = r0
            r1 = r2
            goto L7b
        L73:
            return r8
        L74:
            r0 = move-exception
        L75:
            r9 = r0
            r1 = r8
            goto L7b
        L78:
            r0 = move-exception
            r3 = r9
            goto L75
        L7b:
            Zq.c r0 = ry0.C1560c.a
            Zq.i r0 = r0.j()
            com.kakao.talk.core.exception.NonCrashLogException r2 = new com.kakao.talk.core.exception.NonCrashLogException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Failed to get ContactStruct from local uri: "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r9)
            r9 = 2
            ry0.InterfaceC1569i.a.a(r0, r2, r8, r9, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Jp.d.f(android.net.Uri):e.a");
    }

    public final e.a i(Context context, Cursor cursor) {
        Throwable th;
        String[] strArr = {String.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow("_id")))};
        e.a aVar = new e.a();
        aVar.a = cursor.getString(cursor.getColumnIndexOrThrow("display_name"));
        Throwable th2 = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id = ?", strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex("data1");
                        int columnIndex2 = cursorQuery.getColumnIndex("data2");
                        int columnIndex3 = cursorQuery.getColumnIndex("is_primary");
                        do {
                            String string = cursorQuery.getString(columnIndex);
                            int i = cursorQuery.getInt(columnIndex2);
                            if (i == 0) {
                                i = 2;
                            }
                            aVar.d(i, string, (String) null, cursorQuery.getInt(columnIndex3) != 0);
                        } while (cursorQuery.moveToNext());
                    }
                    Unit unit = Unit.a;
                    CloseableKt.a(cursorQuery, (Throwable) null);
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        try {
            e.a aVar2 = null;
            Cursor cursorQuery2 = context.getContentResolver().query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, null, "contact_id = ?", strArr, null);
            try {
                if (cursorQuery2 != null) {
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            int columnIndex4 = cursorQuery2.getColumnIndex("data1");
                            int columnIndex5 = cursorQuery2.getColumnIndex("data2");
                            int columnIndex6 = cursorQuery2.getColumnIndex("is_primary");
                            while (true) {
                                th = th2;
                                aVar2 = aVar;
                                try {
                                    aVar2.a(1, cursorQuery2.getInt(columnIndex5), cursorQuery2.getString(columnIndex4), "", cursorQuery2.getInt(columnIndex6) != 0);
                                    if (!cursorQuery2.moveToNext()) {
                                        break;
                                    }
                                    th2 = th;
                                    aVar = aVar2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    Throwable th4 = th;
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        CloseableKt.a(cursorQuery2, th4);
                                        throw th5;
                                    }
                                }
                            }
                        } else {
                            aVar2 = aVar;
                            th = null;
                        }
                        Unit unit2 = Unit.a;
                        CloseableKt.a(cursorQuery2, th);
                        return aVar2;
                    } catch (Throwable th6) {
                        th = th6;
                        aVar2 = aVar;
                    }
                }
            } catch (Exception unused2) {
                return aVar2;
            }
        } catch (Exception unused3) {
        }
        return aVar;
    }

    public final String k(Uri uri) throws ContactProviderException {
        if (uri == null) {
            return null;
        }
        e.c cVar = new e.c();
        e.a aVarE = a.e(uri);
        if (aVarE == null) {
            return null;
        }
        String str = aVarE.a;
        if (str == null || StringsKt__StringsKt.z0(str)) {
            aVarE.a = App.I.a().getString(2132026484);
        }
        try {
            return cVar.e(aVarE, 2);
        } catch (VCardException e) {
            throw new ContactProviderException("failed to createVCard", e);
        }
    }
}
